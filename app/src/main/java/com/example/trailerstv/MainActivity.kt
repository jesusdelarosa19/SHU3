package com.example.trailerstv

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.trailerstv.models.Trailer
import com.example.trailerstv.models.TrailerData

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppBackground {
                TrailerListScreen(
                    trailers = TrailerData.trailers,
                    onTrailerClick = { trailer ->
                        val intent = Intent(this, PlayerActivity::class.java)
                        intent.putExtra("title", trailer.title)
                        intent.putExtra("videoUrl", trailer.videoUrl)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1C1F26),
                        Color(0xFF0F1115)
                    )
                )
            )
    ) {
        content()
    }
}

@Composable
fun TrailerListScreen(trailers: List<Trailer>, onTrailerClick: (Trailer) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        items(trailers) { trailer ->
            TrailerCard(trailer, onTrailerClick)
        }
    }
}

@Composable
fun TrailerCard(trailer: Trailer, onClick: (Trailer) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(trailer) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF262A33)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            AsyncImage(
                model = trailer.imageUrl,
                contentDescription = trailer.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    trailer.title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.White,
                        fontSize = 22.sp
                    )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    trailer.description,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color(0xFFB0B3BA),
                        fontSize = 15.sp
                    )
                )
            }
        }
    }
}
