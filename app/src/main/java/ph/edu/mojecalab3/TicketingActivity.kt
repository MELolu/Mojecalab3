package ph.edu.mojecalab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ph.edu.mojecalab3.ui.theme.MojecaLab3Theme
import java.time.Duration
import java.time.Instant

class TicketingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MojecaLab3Theme {
                    Ticketing(modifier = Modifier)
                }
            }
        }
    }



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Ticketing(modifier: Modifier = Modifier) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = Instant.now()
            .plus( Duration.ofDays(2)).toEpochMilli(),
        selectableDates = object: SelectableDates{
            override fun isSelectableDate(utcTimeMillis: Long): Boolean{
                return utcTimeMillis >= Instant.now()
                    .plus(Duration.ofDays(1)).toEpochMilli()
            }
        }

 )
    Column(
        modifier = modifier.background(Color.Black)
    ) {
        Column(
            modifier = modifier.weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = modifier.fillMaxWidth().height(230.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.river),
                    contentDescription = "Museum",
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = modifier.fillMaxWidth().height(230.dp)
                        .background(Color.Black.copy(alpha = 0.7f))
                )
                Text(
                    "official\nTicketing Service",
                    fontSize = 31.sp,
                    fontFamily = playfairDisplay,
                    textAlign = TextAlign.Center,
                    color = Color.White,
                )

            }
            // inner container for date sand ticket
        }
        // bottom bar fo totals
        Row(
            modifier = Modifier.fillMaxWidth().height(80.dp)
                .background(Color(0xFF29f1b))
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                "Total: P500",
                fontSize = 26.sp,
                fontFamily = playfairDisplay,
                color = Color.Black

            )
            Button(
                modifier = Modifier.padding(5.dp),
                onClick = {/*TODO*/},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black
                )
            ){
                Text(
                    "Checkout",
                    fontSize = 20.sp,
                    fontFamily = playfairDisplay,
                    color =Color(color = 0xFFFd29f1b)

                )
            }
        }

    }
}



@Preview(showBackground = true)
@Composable
fun TicketingPreview() {
    MojecaLab3Theme {
        Ticketing(modifier = Modifier)
    }
}