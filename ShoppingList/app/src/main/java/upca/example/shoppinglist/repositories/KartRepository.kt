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
import upca.example.shoppinglist.models.Kart
import upca.example.shoppinglist.models.User
import javax.inject.Inject

class KartRepository @Inject constructor(
    private val db : FirebaseFirestore
) {

    fun fetch() : Flow<ResultWrapper<List<Kart>>> = flow {
        try {
            emit(ResultWrapper.Loading())

            // feth dados locais
            // emit dados locais


            val result = db.collection("karts")
                .whereArrayContains("userIds",Firebase.auth.currentUser?.uid!!)
                .get()
                .await()

            val karts = ArrayList<Kart>()
            for (doc in result.documents) {
                val kart = doc.toObject(Kart::class.java)
                kart?.id = doc.id
                kart?.let {
                    karts.add(kart)
                }
            }
            emit(ResultWrapper.Success(karts.toList()))
        }catch (e: Exception){
            emit(ResultWrapper.Error(e.localizedMessage?:""))
        }
    }.flowOn(Dispatchers.IO)

    fun fetch(kartId:String) : Flow<ResultWrapper<Kart?>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val result = db.
            collection("karts")
                .document(kartId)
                .get()
                .await()

            val kart = result.toObject(Kart::class.java)
            kart?.id = result.id
            emit(ResultWrapper.Success(kart))
        }catch (e: Exception){
            emit(ResultWrapper.Error(e.localizedMessage?:""))
        }
    }.flowOn(Dispatchers.IO)

    fun add(kart: Kart) : Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())
            db.collection("karts")
                .add(kart)
                .await()
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)




}