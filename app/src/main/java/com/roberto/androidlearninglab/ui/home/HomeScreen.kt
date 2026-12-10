package com.roberto.androidlearninglab.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


data class LearningTopic(
    val title: String,
    val description: String
)
private val topics = listOf(
    LearningTopic(
        "CATAS",
        "CaT as A Service api fetch"
    ),
    LearningTopic(
        "Rick & Morty API",
        "Rick & Morty testing API. \nCharacters, Episodes, Info and more..."
    ),
    LearningTopic(
        "Weather App",
        "Weather App based on GPS location from real time data."
    ),
    LearningTopic(
        "PokemonAPI",
        "Pokemon api fetch from API"
    )
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onTopicClick: (LearningTopic) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Android Learning Lab",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Explore our learning modules",
            style = MaterialTheme.typography.bodyMedium
        )

        LazyColumn(
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(topics) { topic ->
                Card(modifier = Modifier.fillMaxWidth()) {

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text= topic.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = topic.description, style = MaterialTheme.typography.bodyMedium)

                        Button(
                            onClick = {
                                onTopicClick(topic)
                            }
                        ) {
                            Text("Open Module")
                        }
                    }
                }

            }
        }
    }
}