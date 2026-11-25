package upca.example.shoppinglist.ui.home.kart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.shoppinglist.models.Kart
import upca.example.shoppinglist.models.Product
import upca.example.shoppinglist.repositories.KartRepository
import upca.example.shoppinglist.repositories.ProductRepository
import upca.example.shoppinglist.repositories.ResultWrapper
import javax.inject.Inject


data class KartViewState (
    var kart: Kart? = null,
    var products : List<Product> = emptyList(),
    var error : String? = null,
    var isLoading : Boolean = false
    )
@HiltViewModel
class KartViewModel @Inject constructor(
    val productRepository: ProductRepository,
    val kartRepository: KartRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(KartViewState())
    val uiState: StateFlow<KartViewState> = _uiState.asStateFlow()

    var kartId : String? = null

    fun fetchKart (kartId:String) {
         this.kartId = kartId
        kartRepository.fetch(kartId).onEach { resultWrapperKart ->

            when(resultWrapperKart){
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = resultWrapperKart.message)
                }
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        kart = resultWrapperKart.data,
                        isLoading = false,
                        error = null,
                    )
                }
            }

            productRepository.fetch(kartId).onEach { resultWrapper ->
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
                            products = resultWrapper.data?:emptyList(),
                            isLoading = false,
                            error = null,
                        )
                    }
                }

            }.launchIn(viewModelScope)


        }.launchIn(viewModelScope)
    }

    fun updateProduct(productId: String, checked: Boolean){
        val db = Firebase.firestore
        db.collection("karts")
            .document(kartId!!)
            .collection("products")
            .document(productId)
            .update("checked", checked)

    }
}
