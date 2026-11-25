package upca.example.mynews.ui.home.articledetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.mynews.models.Article
import upca.example.mynews.repositories.ArticleRepository
import upca.example.shoppinglist.repositories.ResultWrapper
import javax.inject.Inject

data class ArticleDetailViewState(
    val article : Article? = null,
    var isFavorite : Boolean = false,
    val error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class ArticleDetailViewModel @Inject constructor(
    val articleRepository: ArticleRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(ArticleDetailViewState())
    val uiState : StateFlow<ArticleDetailViewState> = _uiState.asStateFlow()
    var url : String? = null

    fun checkFavorite(url: String){
        this.url = url
        articleRepository.getArticle(url).onEach { resultWrapper ->
            when(resultWrapper){
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = resultWrapper.message)
                }
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        article = resultWrapper.data,
                        isFavorite = resultWrapper.data?.isFavorite?:false,
                        isLoading = false,
                        error = null,
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun toggleFavorite(){
        if (!_uiState.value.isFavorite) {
            articleRepository.addFavorite(uiState.value.article!!).onEach { resultWrapper ->
                when (resultWrapper) {
                    is ResultWrapper.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = resultWrapper.message
                        )
                    }

                    is ResultWrapper.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                        )
                    }
                    is ResultWrapper.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isFavorite = true,
                            isLoading = false,
                            error = null,
                        )
                    }
                }
            }.launchIn(viewModelScope)
        }else{
            articleRepository.removeFavorite(uiState.value.article!!).onEach { resultWrapper ->
                when (resultWrapper) {
                    is ResultWrapper.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = resultWrapper.message
                        )
                    }

                    is ResultWrapper.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                        )
                    }
                    is ResultWrapper.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isFavorite = false,
                            isLoading = false,
                            error = null,
                        )
                    }
                }
            }.launchIn(viewModelScope)
        }
    }

}