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
import upca.example.shoppinglist.models.Product
import upca.example.shoppinglist.models.User
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val db : FirebaseFirestore
) {

    fun fetch(kartId:String) : Flow<ResultWrapper<List<Product>>> = flow {
        try {
            emit(ResultWrapper.Loading())
            db.collection("karts")
                .document(kartId)
                .collection("products")
                .snapshotFlow()
                .collect{ result ->
                    val products = ArrayList<Product>()
                    for (doc in result.documents) {
                        val product = doc.toObject(Product::class.java)
                        product?.id = doc.id
                        product?.let {
                            products.add(product)
                        }
                    }
                    emit(ResultWrapper.Success(products.toList()))
                }


        }catch (e: Exception){
            emit(ResultWrapper.Error(e.localizedMessage?:""))
        }
    }.flowOn(Dispatchers.IO)

    fun add(kartId:String, product: Product) : Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())
            db.collection("karts")
                .document(kartId)
                .collection("products")
                .add(product)
                .await()
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)




}