package com.example.ca2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ca2.ui.theme.CA2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CA2Theme {
               Ticket()
            }
        }
    }
}
@Composable
fun Ticket() {
    var name by remember { mutableStateOf("") }
    var seat by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Tare Zameen Par", fontSize = 20.sp)
        Text("Price: 500", fontSize = 15.sp)
        TextField(value=name,onValueChange={name=it},label={Text("Name")})
        TextField(value=seat,onValueChange={seat=it},label={Text("Number of Seats")})
        TextField(value=amount,onValueChange={amount=it},label={Text("Total Amount")})
Button(onClick = {
            val seatInt = seat.toIntOrNull()
            val amountInt = amount.toIntOrNull()
            if (name.isNotEmpty() && seatInt != null && seatInt > 0 && amountInt == 500 * seatInt) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "Movie: Tare Zameen Par\nName: $name\nSeats: $seatInt\nAmount: $amountInt"
                    )
                }
                context.startActivity(Intent.createChooser(intent, "Share via"))
            } else {
                Toast.makeText(context, "Invalid seat count or amount", Toast.LENGTH_SHORT).show()
            }

        }) {
            Text("Book Ticket")
        }
    }
}
