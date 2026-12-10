package com.roberto.androidlearninglab

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.roberto.androidlearninglab.model.Pokemon
import com.roberto.androidlearninglab.ui.home.HomeScreen
import com.roberto.androidlearninglab.ui.theme.AndroidLearningLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidLearningLabTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    HomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        onTopicClick = { topic ->
                            Toast.makeText(
                                this@MainActivity,
                                "${topic.title} selected",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidLearningLabTheme {
        HomeScreen(
            modifier = Modifier.padding(12.dp),
            onTopicClick = { topic ->
//                Toast.makeText(
//                    this@MainActivity,
//                    "${topic.title} selected",
//                    Toast.LENGTH_SHORT
//                ).show()
            }
        )
    }
}