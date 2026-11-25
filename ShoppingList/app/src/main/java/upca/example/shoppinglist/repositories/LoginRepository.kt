package upca.example.shoppinglist.repositories

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import upca.example.shoppinglist.TAG
import upca.example.shoppinglist.models.User
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val db : FirebaseFirestore
) {

    fun login(
        email: String,
        password: String) : Flow<ResultWrapper<Unit>> = flow<ResultWrapper<Unit>> {
            try {
                emit(ResultWrapper.Loading())
                auth.signInWithEmailAndPassword(
                    email, password
                )
                    .await()

                val user = auth.currentUser
                val userDoc = User(
                    name = user?.displayName,
                    email = user?.email,
                    id = user?.uid
                )
                db.collection("users")
                    .document(user?.uid!!)
                    .set(userDoc)
                    .await()

                emit(ResultWrapper.Success(Unit))
            }catch (e: Exception){
                emit(ResultWrapper.Error(e.localizedMessage?:""))
            }
    }.flowOn(Dispatchers.IO)


}