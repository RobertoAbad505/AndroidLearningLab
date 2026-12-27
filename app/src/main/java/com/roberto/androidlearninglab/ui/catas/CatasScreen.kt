package com.roberto.androidlearninglab.ui.catas

import android.annotation.SuppressLint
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


    Text(text = "Catas! Hello world!")
    Button( onClick = {
        //VM implementation goes here...
    }) {
        Text("Print cat")
    }
}


