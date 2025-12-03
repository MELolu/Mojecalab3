package ph.edu.mojecalab3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme

// Fonts
val playfairdisplay = FontFamily(Font(R.font.playfairdisplayregular, weight = FontWeight.Normal))
val optima = FontFamily(Font(R.font.optima, weight = FontWeight.Normal))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MojecaLab3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Homepage(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Homepage(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // Animation states for the museum image
    val imageOffsetY = remember { Animatable(-600f) }
    val imageAlpha = remember { Animatable(0f) }

    // Title & intro animation flags
    var showTitle by remember { mutableStateOf(false) }
    var showIntro by remember { mutableStateOf(false) }

    // Typing animation strings
    val fullTitle = "Experience Art"
    val fullIntro = "We are thrilled to invite you to join us for\nan extraordinary event that will immerse\nyou in the world of art."
    var animatedTitle by remember { mutableStateOf("") }
    var animatedIntro by remember { mutableStateOf("") }

    // Sequence animations
    LaunchedEffect(Unit) {
        // Animate museum image (top → bottom)
        imageOffsetY.animateTo(targetValue = 0f, animationSpec = tween(durationMillis = 1000))
        imageAlpha.animateTo(targetValue = 1f, animationSpec = tween(durationMillis = 1000))

        // Animate title typing
        showTitle = true
        for (i in fullTitle.indices) {
            animatedTitle += fullTitle[i]
            delay(70)
        }

        // Animate intro typing
        showIntro = true
        for (i in fullIntro.indices) {
            animatedIntro += fullIntro[i]
            delay(25)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(top = 20.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Logo
            Icon(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                tint = Color(0xFFFFD700),
                modifier = Modifier.size(90.dp)
            )

            Text(
                text = "Gallery",
                fontFamily = optima,
                color = Color(0xFFFFD700),
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Museum image with top-down animation
            Image(
                painter = painterResource(id = R.drawable.louvre),
                contentDescription = "Louvre",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .graphicsLayer {
                        translationY = imageOffsetY.value
                        alpha = imageAlpha.value
                    }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Title typing animation
            if (showTitle) {
                Text(
                    text = animatedTitle,
                    fontFamily = playfairdisplay,
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Intro typing animation
            if (showIntro) {
                Text(
                    text = animatedIntro,
                    fontFamily = optima,
                    fontSize = 22.sp,
                    color = Color.LightGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            // Explore button
            Button(
                onClick = { context.startActivity(Intent(context, ExploreActivity::class.java)) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp)
            ) {
                Text(
                    text = "Explore Now",
                    color = Color.Black,
                    fontFamily = optima,
                    fontSize = 22.sp
                )
            }
        }
    }
}
