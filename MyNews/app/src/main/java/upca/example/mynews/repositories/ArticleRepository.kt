package upca.example.mynews.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import upca.example.mynews.models.Article
import upca.example.mynews.models.ArticleDao
import upca.example.shoppinglist.repositories.ResultWrapper
import java.util.Collections.emptyList
import javax.inject.Inject

class ArticleRepository @Inject constructor(
    private val client : OkHttpClient,
    private val articleDao : ArticleDao?
) {

    fun fetch(category: String) : Flow<ResultWrapper<List<Article>>> = flow {
        try {
            emit(ResultWrapper.Loading())

            val urlString = when (category){
                "business" -> "https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=1765f87e4ebc40229e80fd0f75b6416c"
                "sports" -> "https://newsapi.org/v2/top-headlines?country=us&category=sports&apiKey=1765f87e4ebc40229e80fd0f75b6416c"
                "health" -> "https://newsapi.org/v2/top-headlines?country=us&category=health&apiKey=1765f87e4ebc40229e80fd0f75b6416c"
                else -> "https://newsapi.org/v2/top-headlines?country=us&apiKey=1765f87e4ebc40229e80fd0f75b6416c"
            }

            val articlesResult: MutableList<Article> = mutableListOf()

            val request = Request.Builder()
                .url(urlString)
                .build()
            val response = client.newCall(request).execute()
            response.use {
                if (response.isSuccessful) {
                    val result = response.body.string()
                    val jsonResult = JSONObject(result)
                    val status = jsonResult.getString("status")
                    if (status == "ok") {
                        val articlesJson = jsonResult.getJSONArray("articles")
                        for (index in 0..<articlesJson.length()) {
                            val articleJson = articlesJson.getJSONObject(index)
                            val article = Article.fromJson(articleJson)
                            if (articlesResult.none { it.url == article.url }) {
                                articlesResult.add(article)
                                articleDao?.insert(article)
                            }
                        }
                        emit(ResultWrapper.Success(articlesResult.toList()))
                    }
                } else {
                    emit(ResultWrapper.Error("Falha no site"))
                }
            }
        }catch (e: Exception){
            emit(ResultWrapper.Error(e.localizedMessage?:""))
        }
    }.flowOn(Dispatchers.IO)

    fun getAll() : Flow<ResultWrapper<List<Article>>> = flow {
        try {
            val articles = articleDao?.getAll()
            emit(ResultWrapper.Success(articles ?: emptyList()))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    fun getFavorites() : Flow<ResultWrapper<List<Article>>> = flow {
        try {
            val articles = articleDao?.getFavorites()
            emit(ResultWrapper.Success(articles ?: emptyList()))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    fun getArticle(url:String) : Flow<ResultWrapper<Article?>> = flow {
        try {
            val article = articleDao?.getId(url)
            emit(ResultWrapper.Success(article))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    fun addFavorite(article: Article) : Flow<ResultWrapper<Unit>> = flow {
        try {
            articleDao?.insert(article.apply { isFavorite = true })
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    fun removeFavorite(article: Article) : Flow<ResultWrapper<Unit>> = flow {
        try {
            articleDao?.insert(article.apply { isFavorite = false })
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)
}