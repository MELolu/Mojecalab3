package ph.edu.mojecalab3

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme

// 1. Data class


// 2. Main ExhibitPage Activity
class ExhibitPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Receive data from Intent
        val title = intent.getStringExtra("title") ?: "Unknown Title"
        val years = intent.getStringExtra("years") ?: "Unknown Years"
        val imageRes = intent.getIntExtra("imageRes", -1)

        setContent {
            MojecaLab3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    ExhibitScreen(
                        title = title,
                        years = years,
                        imageRes = imageRes,
                        onBack = { finish() },
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}

// 3. Exhibit Screen UI
@Composable
fun ExhibitScreen(
    title: String,
    years: String,
    imageRes: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Back Button
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Exhibit Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.Black),
            colors = CardDefaults.cardColors(containerColor = Color.Black)
        ) {
            // Artwork Image
            if (imageRes != -1) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp)
                        .clip(RoundedCornerShape(topStart = 200.dp, topEnd = 200.dp))
                        .background(Color.Black),
                    contentScale = ContentScale.Crop
                )
            }

            // Golden Info Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFD4A72C))
                    .padding(12.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = years,
                    fontSize = 14.sp,
                    color = Color(0xFF303030)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quote Section
        Text(
            text = "“It is a captivating image of exquisite elegance and reveals the artistic genius of Leonardo’s incomparable creative mind.”",
            color = Color.LightGray,
            fontSize = 14.sp,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
            lineHeight = 20.sp,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}
