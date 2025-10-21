package ph.edu.mojecalab3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme
import ph.edu.mojecalab3.playfairDisplay
import ph.edu.mojecalab3.optima

class ExploreActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MojecaLab3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ExploreScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ExploreScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.Black)
            .padding(top = 20.dp, start = 5.dp, end = 20.dp, bottom = 20.dp)
    ) {
        // Title
        Text(
            text = "Explore",
            color = Color(0xFFFFD700),
            fontSize = 42.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = playfairDisplay,
        )

        Divider(
            color = Color.Gray,
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 6.dp)
        )

        // Section Title and Tickets
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Upcoming Event",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = optima,
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = {
                        val intent = Intent(context, TicketingActivity::class.java)
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        "Tickets",
                        color = Color.White,
                        fontFamily = optima,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = "Arrow",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Event Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column {
                Image(
                    painter = painterResource(id = R.drawable.renaissance),
                    contentDescription = "Renaissance Art",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 400.dp) // Adjusted for better screen fit
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.DarkGray)
                        .padding(12.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(80.dp)
                    ) {
                        Text(
                            text = "10",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = optima,
                        )
                        Text(
                            text = "OCT",
                            color = Color.White,
                            fontSize = 35.sp,
                            fontFamily = optima
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Renaissance Exhibition",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            fontFamily = optima,
                        )
                        Text(
                            text = "9:00 AM - 6:00 PM",
                            color = Color.White,
                            fontSize = 18.sp
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = Color(0xFFFFD700))) {
                                    append("Indulge in the rich tapestry\nof Renaissance art")
                                }
                            },
                            fontSize = 20.sp
                        )
                        Text(
                            text = "+33 (0)1 23 45 67 89",
                            color = Color.White,
                            fontSize = 22.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFD700))
                        .clickable {
                            val intent = Intent(context, ArtistsActivity::class.java)
                            context.startActivity(intent)
                        }
                        .padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Visit Gallery",
                        color = Color.Black,
                        fontWeight = FontWeight.Medium,
                        fontSize = 22.sp,
                        fontFamily = playfairDisplay,
                    )
                }

            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
