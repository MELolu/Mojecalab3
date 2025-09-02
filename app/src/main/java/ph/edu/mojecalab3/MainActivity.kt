package ph.edu.mojecalab3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme

// ✅ Custom fonts
val playfairDisplay = FontFamily(Font(R.font.playfairdisplayregular, weight = FontWeight.Normal))
val optima = FontFamily(Font(R.font.optima, weight = FontWeight.Normal)) // Make sure optima.ttf is in res/font/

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

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(top = 50.dp) // Approx. 1.25 inches top padding
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo
            Icon(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                tint = Color(0xFFFFD700),
                modifier = Modifier
                    .size(90.dp)
                    .padding(top = 5.dp)
            )

            Text(
                text = "Gallery",
                fontFamily = optima,
                color = Color(0xFFFFD700),
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 👉 Image only inside the Box
            Box {
                Image(
                    painter = painterResource(id = R.drawable.louvre),
                    contentDescription = "Louvre",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(600.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }

            // 👇 This text is now *below* the image
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Experience Art",
                fontFamily = playfairDisplay,
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "We are thrilled to invite you to join us for\n" +
                        "an extraordinary event that will immerse\n" +
                        "you in the world of art.",
                fontFamily = optima,
                fontSize = 22.sp,
                color = Color.LightGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    val intent = Intent(context, ExploreActivity::class.java)
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .height(50.dp)
                    .width(180.dp)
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


@Preview(showBackground = true)
@Composable
fun HomepagePreview() {
    MojecaLab3Theme {
        Homepage()
    }
}
