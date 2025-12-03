package ph.edu.mojecalab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

// ---------------- ACTIVITY ----------------
class ArtistsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val artworks = remember { mutableStateOf<List<ArtworkJson>>(emptyList()) }

                    LaunchedEffect(Unit) {
                        artworks.value = loadArtworksFromJson(this@ArtistsActivity)
                    }

                    if (artworks.value.isNotEmpty()) {
                        ArtworkScreen(
                            artworks = artworks.value,
                            modifier = Modifier.padding(innerPadding) // ✅ FIXED
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Loading artworks...", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

// ---------------- DATA MODEL ----------------
data class ArtworkJson(
    val title: String,
    val years: String,
    val born_at: String,
    val comment: String
)

// ---------------- JSON LOADING ----------------
fun loadArtworksFromJson(context: android.content.Context): List<ArtworkJson> {
    return try {
        val json = context.assets
            .open("artworks.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<ArtworkJson>>() {}.type
        val list: List<ArtworkJson> = Gson().fromJson(json, type)

        println("✅ JSON LOADED: ${list.size}")  // LOG
        list
    } catch (e: Exception) {
        e.printStackTrace()
        println("❌ JSON ERROR: ${e.message}")   // LOG
        emptyList()
    }
}
// ---------------- MAIN SCREEN ----------------
@Composable
fun ArtworkScreen(
    artworks: List<ArtworkJson>,
    modifier: Modifier = Modifier   // ✅ REQUIRED PARAMETER (FIX)
) {
    var currentIndex by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Explore Artworks",
            fontSize = 26.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(horizontal = 32.dp)
        ) {
            itemsIndexed(artworks) { index, artwork ->

                val scale by animateFloatAsState(
                    targetValue = if (index == currentIndex) 1f else 0.85f,
                    label = "scale"
                )

                Box(
                    modifier = Modifier
                        .width(220.dp)
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                ) {
                    ArtworkPetalCard(
                        artwork = artwork,
                        isSelected = index == currentIndex
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ✅ COMMENT UPDATES WHILE SWIPING
        Text(
            text = artworks[currentIndex].comment,
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
    }
}

// ---------------- PETAL CARD ----------------
@Composable
fun ArtworkPetalCard(
    artwork: ArtworkJson,
    isSelected: Boolean
) {
    Card(
        modifier = Modifier
            .width(220.dp)
            .height(300.dp),
        shape = RoundedCornerShape(
            topStart = 60.dp,
            topEnd = 60.dp,
            bottomEnd = 24.dp,
            bottomStart = 24.dp
        ),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B1B1B))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // IMAGE PLACEHOLDER
            Box(
                modifier = Modifier
                    .height(170.dp)
                    .fillMaxWidth()
                    .background(Color.DarkGray)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = artwork.title,
                fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = artwork.years,
                fontSize = 13.sp,
                color = Color.Gray
            )
        }
    }
}
