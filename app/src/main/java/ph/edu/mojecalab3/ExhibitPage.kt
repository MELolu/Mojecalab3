package ph.edu.mojecalab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

// Data class for artwork
data class Artwork(
    val title: String,
    val years: String,
    val born_at: String,
    val comment: String,
    val imageRes: Int
)

class ExhibitPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Load artworks from JSON
        val artworks = loadArtworks()

        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    ArtworkCarousel(
                        artworks = artworks,
                        onBack = { finish() },
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }

    // Load artworks from assets/artworks.json
    private fun loadArtworks(): List<Artwork> {
        return try {
            val inputStream = assets.open("artworks.json")
            val reader = InputStreamReader(inputStream)
            val type = object : TypeToken<List<Artwork>>() {}.type
            Gson().fromJson<List<Artwork>>(reader, type)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}

@Composable
fun ArtworkCarousel(
    artworks: List<Artwork>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentIndex by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp)
    ) {
        // Back button
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (artworks.isNotEmpty()) {
            // Horizontal swipe carousel
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures { _, dragAmount ->
                            if (dragAmount < -20 && currentIndex < artworks.lastIndex) {
                                currentIndex++
                            } else if (dragAmount > 20 && currentIndex > 0) {
                                currentIndex--
                            }
                        }
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                itemsIndexed(artworks) { index, artwork ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .fillMaxHeight()
                            .width(300.dp)
                            .clip(RoundedCornerShape(150.dp))
                            .background(Color.Black)
                    ) {
                        Column {
                            Image(
                                painter = painterResource(id = artwork.imageRes),
                                contentDescription = artwork.title,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp)
                                    .clip(RoundedCornerShape(topStart = 150.dp, topEnd = 150.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFD4A72C))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = artwork.title,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                                Text(
                                    text = artwork.years,
                                    fontSize = 14.sp,
                                    color = Color(0xFF303030)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Display comment for the current artwork
            Text(
                text = artworks[currentIndex].comment,
                color = Color.LightGray,
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 20.sp,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }
    }
}
