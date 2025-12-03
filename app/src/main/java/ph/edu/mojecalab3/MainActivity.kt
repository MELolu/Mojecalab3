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

// Fonts
val playfairdisplay = FontFamily(Font(R.font.playfairdisplayregular))
val optima = FontFamily(Font(R.font.optima))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Homepage(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
@Composable
fun Homepage(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // ---------------- ANIMATION STATES ----------------
    val imageReveal = remember { Animatable(0f) }

    var animatedTitle by remember { mutableStateOf("") }
    var animatedIntro by remember { mutableStateOf("") }

    val fullTitle = "Experience Art"
    val fullIntro =
        "We are thrilled to invite you to join us for\nan extraordinary event that will immerse\nyou in the world of art."

    // ---------------- SEQUENCE ----------------
    LaunchedEffect(Unit) {

        // ✅ 1. IMAGE REVEAL (TOP → BOTTOM)
        imageReveal.animateTo(
            targetValue = 1f,
            animationSpec = tween(1200)
        )

        delay(300)

        // ✅ 2. TITLE TYPING
        animatedTitle = ""
        for (char in fullTitle) {
            animatedTitle += char
            delay(70)
        }

        delay(300)

        // ✅ 3. INTRO TYPING
        animatedIntro = ""
        for (char in fullIntro) {
            animatedIntro += char
            delay(25)
        }
    }

    // ---------------- UI ----------------
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(top = 20.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {

            // Logo
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.size(90.dp)
            )

            Text(
                text = "Gallery",
                fontFamily = optima,
                color = Color(0xFFFFD700),
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // ✅ TRUE TOP → BOTTOM IMAGE REVEAL
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.louvre),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(imageReveal.value) // ✅ REVEAL EFFECT
                        .align(Alignment.TopCenter)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ✅ TITLE TYPING
            Text(
                text = animatedTitle,
                fontFamily = playfairdisplay,
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            // ✅ INTRO TYPING
            Text(
                text = animatedIntro,
                fontFamily = optima,
                fontSize = 20.sp,
                color = Color.LightGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ✅ BUTTON APPEARS AFTER INTRO
            if (animatedIntro.isNotEmpty()) {
                Button(
                    onClick = {
                        context.startActivity(
                            Intent(context, ExploreActivity::class.java)
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFD700)
                    ),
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
}
