package ph.edu.mojecalab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme
import kotlin.math.roundToInt

class ArtistsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MojecaLab3Theme {
                ArtistsScreen()
            }
        }
    }
}

/* ---------------- MAIN SCREEN ---------------- */
@Composable
fun ArtistsScreen() {
    val selectedTabIndex = remember { mutableStateOf(0) }
    val tabs = listOf("Artists", "Artworks")

    Box(Modifier.fillMaxSize()) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Title
            Text(
                "Explore the art of Renaissance",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Search bar
            var searchText by remember { mutableStateOf("") }
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "search") },
                placeholder = { Text("Type to search...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Tabs
            TabRow(
                selectedTabIndex = selectedTabIndex.value,
                containerColor = Color.Transparent
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex.value == index,
                        onClick = { selectedTabIndex.value = index },
                        text = {
                            Text(
                                title,
                                color = if (selectedTabIndex.value == index) Color(0xFFFFD700)
                                else Color.Gray
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Carousel
            when (selectedTabIndex.value) {
                0 -> CarouselWheel3Visible(
                    items = artistsList.map { Triple(it.avatarRes, it.name, it.comment) }
                )
                1 -> CarouselWheel3Visible(
                    items = artistsList.flatMap { artist ->
                        artist.artworks.map { artwork ->
                            Triple(artwork.imageRes, artwork.title, artwork.comment)
                        }
                    }
                )
            }
        }
    }
}

/* ---------------- DATA MODELS ---------------- */
data class Artwork(
    val title: String,
    val years: String,
    val imageRes: Int,
    val comment: String = ""
)

data class Artist(
    val name: String,
    val years: String,
    val avatarRes: Int,
    val artworks: List<Artwork>,
    val comment: String = ""
)

/* ---------------- SAMPLE DATA ---------------- */
val artistsList = listOf(
    Artist(
        "Leonardo da Vinci", "1452 - 1519", R.drawable.leonardo_da_vinci,
        artworks = listOf(
            Artwork("Mona Lisa", "1503–1519", R.drawable.mona_lisa, comment = "Famous portrait"),
            Artwork("Lady Ermine", "1489–91", R.drawable.lady_ermine, comment = "Detailed work"),
            Artwork("Litta Madonna", "1490", R.drawable.litta_madonna, comment = "Early masterpiece")
        ),
        comment = "Master of Renaissance art"
    ),
    Artist(
        "Michelangelo", "1475 - 1564", R.drawable.michelangelo,
        artworks = listOf(
            Artwork("David", "1501–1504", R.drawable.david, comment = "Iconic sculpture"),
            Artwork("Delphic Sibyl", "1508–12", R.drawable.delphic_sibyl, comment = "Fresco painting"),
            Artwork("Saint Anthony", "1487–88", R.drawable.torment_of_saint_anthony, comment = "Religious theme")
        ),
        comment = "Sculptor, painter, architect"
    ),
    Artist(
        "Gustav Klimt", "1862 - 1918", R.drawable.gustav_klimt,
        artworks = listOf(
            Artwork("Adele Bloch-Bauer", "1907", R.drawable.adele_bloch_bauer, comment = "Golden portrait"),
            Artwork("Lady with Fan", "1917–18", R.drawable.lady_with_fan, comment = "Symbolist style"),
            Artwork("The Kiss", "1907–08", R.drawable.the_kiss, comment = "Famous love painting")
        ),
        comment = "Austrian symbolist painter"
    )
)

/* ---------------- 3-ITEM VISIBLE WHEEL CAROUSEL (\ | /) ---------------- */
@Composable
fun CarouselWheel3Visible(items: List<Triple<Int, String, String>>) {
    var currentIndex by remember { mutableStateOf(0) }

    val centerYOffset = (-30).dp.toPx() // center highest
    val sideYOffset = 20.dp.toPx()      // sides slightly lower
    val sideRotationY = 25f             // side rotation for / \ effect

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(450.dp)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    if (dragAmount.x > 20) {
                        currentIndex = (currentIndex - 1 + items.size) % items.size
                        change.consume()
                    } else if (dragAmount.x < -20) {
                        currentIndex = (currentIndex + 1) % items.size
                        change.consume()
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        for (offset in -1..1) {
            val index = (currentIndex + offset + items.size) % items.size
            val item = items[index]

            val scale = if (offset == 0) 1.2f else 0.85f
            val alpha = if (offset == 0) 1f else 0.5f
            val xOffset = offset * 240.dp.toPx()
            val yOffset = if (offset == 0) centerYOffset else sideYOffset
            val rotationY = when (offset) {
                -1 -> sideRotationY
                1 -> -sideRotationY
                else -> 0f
            }

            Box(
                modifier = Modifier
                    .offset { IntOffset(xOffset.roundToInt(), yOffset.roundToInt()) }
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.alpha = alpha
                        this.rotationY = rotationY
                    }
            ) {
                val (imageRes, title, comment) = item
                ArchedPetalCard(imageRes, title, "", comment, Modifier.width(220.dp))
            }
        }
    }
}

/* ---------------- ARCHED PETAL CARD ---------------- */
@Composable
fun ArchedPetalCard(
    imageRes: Int,
    title: String,
    years: String,
    comment: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier
                .height(360.dp)
                .fillMaxWidth()
                .clip(ArchedTopShape)
                .background(Color.Black),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0B01C))
                .padding(10.dp)
        ) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            if(years.isNotEmpty()) Text(years, fontSize = 12.sp, color = Color.DarkGray)
            if(comment.isNotEmpty()) Text(comment, fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}

/* ---------------- ARCHED TOP SHAPE ---------------- */
val ArchedTopShape = object : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = Path().apply {
            moveTo(0f, size.height)
            lineTo(0f, size.height * 0.35f)
            quadraticBezierTo(size.width / 2f, 0f, size.width, size.height * 0.35f)
            lineTo(size.width, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}

/* ---------------- Extension to convert dp to px ---------------- */
@Composable
fun Dp.toPx(): Float {
    return this.value * LocalDensity.current.density
}
