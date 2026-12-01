package upca.example.shoppinglist.ui.home.kart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.shoppinglist.models.Product
import upca.example.shoppinglist.repositories.ProductRepository
import upca.example.shoppinglist.repositories.ResultWrapper
import javax.inject.Inject


data class AddProductViewState (
    var productName : String = "",
    var productQuantity : Double = 0.0,
    var error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class AddProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddProductViewState())
    val uiState: StateFlow<AddProductViewState> = _uiState.asStateFlow()

    fun editProductName(name: String){
        _uiState.value = _uiState.value.copy(
            productName = name)
    }

    fun editProductQuantity(value: Double){
        _uiState.value = _uiState.value.copy(
            productQuantity = value)
    }

    fun addProduct (kartId : String) {
        val product = Product(
            name = _uiState.value.productName,
            quantity = _uiState.value.productQuantity,
            checked = false
        )

        productRepository.add(kartId, product).onEach { resultWrapper ->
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
                        error = null
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = null
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
