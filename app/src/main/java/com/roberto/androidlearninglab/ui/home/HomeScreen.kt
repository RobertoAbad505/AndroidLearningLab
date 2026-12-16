package com.roberto.androidlearninglab.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.unit.dp
import com.roberto.androidlearninglab.navigation.AppRoutes


data class LearningTopic(
    val title: String,
    val description: String,
    val route: String? = null
)
private val topics = listOf(
    LearningTopic(
        "CATAS",
        "CaT as A Service api fetch",
        route = AppRoutes.CATAS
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
    ),
    LearningTopic(
        "MyIP API",
        "Fetch your public IP address to know which IP uses your device for HTTP requests.",
        route = AppRoutes.MY_PUBLIC_IP
    ),
    LearningTopic(
        "API 2",
        "API 2"
    ),
    LearningTopic(
        "API 3",
        "API 3"
    ),
    LearningTopic(
        "About",
        "About this app's developer",
        route = AppRoutes.ABOUT
    )
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onTopicClick: (LearningTopic) -> Unit
) {
    //small static implementation of scrolling - Settings, static menus
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .verticalScroll(rememberScrollState())
//    )

    //lazy implementation - dynamic data implementation
//    LazyColumn(
//        modifier = modifier.fillMaxSize(),
//        contentPadding = PaddingValues(16.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(state = rememberScrollState())
            .padding(16.dp)
            .padding(vertical = 50.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Android Learning Lab",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Explore our learning modules",
            style = MaterialTheme.typography.bodyMedium
        )

        topics.forEach { topic ->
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