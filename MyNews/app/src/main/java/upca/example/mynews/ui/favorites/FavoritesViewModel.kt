package upca.example.mynews.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.mynews.repositories.ArticleRepository
import upca.example.mynews.ui.home.ArticlesViewState
import upca.example.shoppinglist.repositories.ResultWrapper
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val articleRepository: ArticleRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArticlesViewState())
    val uiState: StateFlow<ArticlesViewState> = _uiState.asStateFlow()

    fun fetchFavorites() {
        articleRepository.getFavorites().onEach { resultWrapper ->
            when (resultWrapper) {
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = resultWrapper.message
                    )
                }
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        articles = resultWrapper.data ?: emptyList(),
                        isLoading = false,
                        error = null
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
