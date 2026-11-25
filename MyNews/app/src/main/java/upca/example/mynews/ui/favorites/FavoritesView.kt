package upca.example.mynews.ui.favorites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import upca.example.mynews.Screen
import upca.example.mynews.helpers.encodeURL
import upca.example.mynews.models.Article
import upca.example.mynews.ui.home.ArticleRowView
import upca.example.mynews.ui.home.ArticlesViewState
import upca.example.mynews.ui.theme.MyNewsTheme
import java.util.Date

@Composable
fun FavoritesView(
    modifier: Modifier = Modifier,
    navController: NavController = rememberNavController()
) {
    val viewModel: FavoritesViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    FavoritesViewContent(
        modifier = modifier,
        uiState = uiState,
        navController = navController
    )

    LaunchedEffect(Unit) {
        viewModel.fetchFavorites()
    }
}

@Composable
fun FavoritesViewContent(
    modifier: Modifier = Modifier,
    uiState: ArticlesViewState = ArticlesViewState(),
    navController: NavController = rememberNavController()
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }
            uiState.error != null -> {
                Text(text = uiState.error)
            }
            uiState.articles.isEmpty() -> {
                Text(text = "Sem artigos favoritos")
            }
            else -> {
                LazyColumn {
                    items(
                        items = uiState.articles
                    ) { article ->
                        ArticleRowView(
                            modifier = Modifier.clickable {
                                navController.navigate(
                                    Screen.ArticleDetail.route
                                        .replace("{title}", article.title ?: "no title")
                                        .replace("{url}", article.url.encodeURL())
                                )
                            },
                            article = article
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoritesViewPreview() {
    MyNewsTheme {
        FavoritesViewContent(
            uiState = ArticlesViewState(
                articles = listOf(
                    Article(
                        title = "Artigo Favorito",
                        description = "Descrição do artigo favorito",
                        publishedAt = Date(),
                        isFavorite = true
                    )
                )
            )
        )
    }
}
