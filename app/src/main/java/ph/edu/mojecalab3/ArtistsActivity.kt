    package ph.edu.mojecalab3

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.foundation.Image
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.*
    import androidx.compose.foundation.lazy.LazyRow
    import androidx.compose.foundation.lazy.items
    import androidx.compose.foundation.rememberScrollState
    import androidx.compose.foundation.shape.CircleShape
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.foundation.verticalScroll
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Search
    import androidx.compose.material3.*
    import androidx.compose.runtime.*
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.draw.clip
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.layout.ContentScale
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.text.SpanStyle
    import androidx.compose.ui.text.buildAnnotatedString
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextOverflow
    import androidx.compose.ui.text.withStyle
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme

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

    @Composable
    fun ArtistsScreen() {
        val selectedTabIndex = remember { mutableStateOf(0) }
        val tabs = listOf("Artists", "Artworks")

        Box(modifier = Modifier.fillMaxSize()) {
            // Background Image
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Spacer(modifier = Modifier.height(30.dp))

                // Title with highlighted Renaissance
                Text(
                    buildAnnotatedString {
                        append("Explore the art of ")
                        withStyle(SpanStyle(color = Color(0xFFFFD700))) {
                            append("Renaissance")
                        }
                    },
                    fontSize = 28.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Search Box
                var searchText by remember { mutableStateOf("") }

                TextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Type to search...") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search Icon",
                            tint = Color.Gray
                        )
                    },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.scan), // ← palitan ng tamang icon
                            contentDescription = "Scan Icon",
                            modifier = Modifier.size(20.dp),
                            tint = Color.Gray
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White.copy(alpha = 0.9f),
                        focusedContainerColor = Color.White.copy(alpha = 0.95f),
                        disabledContainerColor = Color.White.copy(alpha = 0.9f),
                        cursorColor = Color.Black,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Tabs
                TabRow(
                    selectedTabIndex = selectedTabIndex.value,
                    contentColor = Color(0xFFFFD700),
                    containerColor = Color.Transparent
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTabIndex.value == index,
                            onClick = { selectedTabIndex.value = index },
                            text = {
                                Text(
                                    text = title,
                                    color = if (selectedTabIndex.value == index) Color(0xFFFFD700) else Color.Gray,
                                    fontSize = 16.sp,
                                    fontWeight = if (selectedTabIndex.value == index) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                when (selectedTabIndex.value) {
                    0 -> ArtistsTabContent()
                    1 -> ArtworksTabContent()
                }
            }
        }
    }

    // Data Models
    data class Artwork(
        val title: String,
        val years: String,
        val imageRes: Int
    )

    data class Artist(
        val name: String,
        val years: String,
        val avatarRes: Int,
        val artworks: List<Artwork>
    )

    // Sample Data
    val artistsList = listOf(
        Artist(
            name = "Leonardo da Vinci",
            years = "1452 - 1519",
            avatarRes = R.drawable.leonardo_da_vinci,
            artworks = listOf(
                Artwork("Mona Lisa", "c. 1503–19", R.drawable.mona_lisa),
                Artwork("Lady Ermine", "c. 1489–91", R.drawable.lady_ermine),
                Artwork("Litta Madonna", "c. 1490", R.drawable.litta_madonna)
            )
        ),
        Artist(
            name = "Michelangelo Buonarroti",
            years = "1475 - 1564",
            avatarRes = R.drawable.michelangelo,
            artworks = listOf(
                Artwork("David", "1501–1504", R.drawable.david),
                Artwork("Delphic Sibyl", "c. 1508–12", R.drawable.delphic_sibyl),
                Artwork("The Torment of Saint Anthony", "c. 1487–88", R.drawable.torment_of_saint_anthony)
            )
        ),
        Artist(
            name = "Gustav Klimt",
            years = "1862 - 1918",
            avatarRes = R.drawable.gustav_klimt,
            artworks = listOf(
                Artwork("Adele Bloch-Bauer", "1907", R.drawable.adele_bloch_bauer),
                Artwork("Lady with Fan", "1917–18", R.drawable.lady_with_fan),
                Artwork("The Kiss", "1907–08", R.drawable.the_kiss)
            )
        )
    )

    @Composable
    fun ArtistsTabContent() {
        Column {
            artistsList.forEach { artist ->
                ArtistCard(artist)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    @Composable
    fun ArtistCard(artist: Artist) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = artist.avatarRes),
                    contentDescription = "${artist.name} avatar",
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        artist.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        artist.years,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow {
                items(artist.artworks) { artwork ->
                    ArtworkCard(artwork)
                }
            }
        }
    }

    @Composable
    fun ArtworkCard(artwork: Artwork) {
        Card(
            modifier = Modifier
                .width(260.dp)
                .padding(end = 12.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
        ) {
            Column {
                Image(
                    painter = painterResource(id = artwork.imageRes),
                    contentDescription = artwork.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                    contentScale = ContentScale.Crop
                )
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        artwork.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        artwork.years,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }

    @Composable
    fun ArtworksTabContent() {
        val allArtworks = artistsList.flatMap { it.artworks }

        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            items(allArtworks) { artwork ->
                ArtworkCard(artwork)
            }
        }
    }
