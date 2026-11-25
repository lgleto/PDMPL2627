package upca.example.shoppinglist.ui.login

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.shoppinglist.TAG
import upca.example.shoppinglist.models.User
import upca.example.shoppinglist.repositories.LoginRepository
import upca.example.shoppinglist.repositories.ResultWrapper
import javax.inject.Inject


data class LoginState (
    var email : String? = null,
    var password : String? = null,
    var error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    val loginRepository: LoginRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(LoginState())
    val uiState : StateFlow<LoginState> = _uiState.asStateFlow()

    fun updateEmail(email : String){
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun updatePassword(password : String){
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun login(onSuccess : () -> Unit){
        if (_uiState.value.email.isNullOrEmpty()) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = "Email is required")
            return
        }

        if (_uiState.value.password.isNullOrEmpty()) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = "Password is required")
            return
        }

        //_uiState.value = _uiState.value.copy(isLoading = true)
        loginRepository.login(
            _uiState.value.email!!,
            _uiState.value.password!!
        ).onEach { resultWrapper ->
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
                        isLoading = false,
                        error = null,
                        )
                    onSuccess()
                }
            }

        }.launchIn(viewModelScope)
    }



}