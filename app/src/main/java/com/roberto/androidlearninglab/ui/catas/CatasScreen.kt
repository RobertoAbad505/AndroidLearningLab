package com.roberto.androidlearninglab.ui.catas

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import com.roberto.androidlearninglab.data.repository.CatsRepositoryImpl
import com.roberto.androidlearninglab.model.Cat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

@Composable
fun CatasScreen() {
    val repository = CatsRepositoryImpl()
    val scope = rememberCoroutineScope()

    Text(text = "Catas! Hello world!")
    Button( onClick = {

        scope.launch {
            val cats = repository.fetchCats(skip = 0, limit = 4)

            cats.forEach { cat ->
                Log.d("CatasScreen", "ID: ${cat.id}")
                Log.d("CatasScreen", "Tags: ${cat.tags}")
                Log.d("CatasScreen", "Image URL: ${cat.imageUrl}")
            }

            val flowCats = repository.fetchCatsFlow(
                skip = 0,
                limit = 4
            ).collect { list ->
                list.forEach { cat ->
                    Log.d("CatasScreen", "ID: ${cat.id}")
                    Log.d("CatasScreen", "Tags: ${cat.tags}")
                    Log.d("CatasScreen", "Image URL: ${cat.imageUrl}")
                }
            }
        }
    }) {
        Text("Print cat")
    }
}


