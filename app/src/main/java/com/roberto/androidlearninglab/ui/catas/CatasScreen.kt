package com.roberto.androidlearninglab.ui.catas

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.roberto.androidlearninglab.model.Cat

@Composable
fun CatasScreen() {
    Text(text = "Catas! Hello world!")
    Button( onClick = {
        val cat = Cat(
            id = "gjlDmSEsKJFyk0Zz",
            tags = listOf("cute", "sleeping"),
            mimeType = "image/jpeg",
            createdAt = "2016-10-09T12:51:24.421Z"
        )
        Log.d("CatasScreen", "Cat ID: ${cat.id}")
        Log.d("CatasScreen", "Cat Tags: ${cat.tags}")
        Log.d("CatasScreen", "Created At: ${cat.createdAt}")
        Log.d("CatasScreen", "Image URL: ${cat.imageUrl}")
    }) {
        Text("Print cat")
    }
}
