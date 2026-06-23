package com.example.bakeryrevenuecalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bakeryrevenuecalculator.ui.theme.BakeryRevenueCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BakeryRevenueCalculatorTheme {
                BakeryRevenueCalculator()
            }
        }
    }
}

@Composable
fun BakeryRevenueCalculator() {
    val currencySymbol = "$"

    var cookiePrice by remember { mutableStateOf("") }
    var cookiesSold by remember { mutableStateOf("") }
    var muffinPrice by remember { mutableStateOf("") }
    var muffinsSold by remember { mutableStateOf("") }
    var cakePrice by remember { mutableStateOf("") }
    var cakesSold by remember { mutableStateOf("") }

    val cookieRevenue = (cookiePrice.toDoubleOrNull() ?: 0.0) * (cookiesSold.toIntOrNull() ?: 0)
    val muffinRevenue = (muffinPrice.toDoubleOrNull() ?: 0.0) * (muffinsSold.toIntOrNull() ?: 0)
    val cakeRevenue   = (cakePrice.toDoubleOrNull()  ?: 0.0) * (cakesSold.toIntOrNull()  ?: 0)
    val totalRevenue  = cookieRevenue + muffinRevenue + cakeRevenue

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Text(
                text = "Bakery Revenue Calculator",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Enter the sales information for each product",
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = cookiePrice,
                onValueChange = { cookiePrice = it },
                label = { Text("Price per cookie") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = cookiesSold,
                onValueChange = { cookiesSold = it },
                label = { Text("Cookies sold") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = muffinPrice,
                onValueChange = { muffinPrice = it },
                label = { Text("Price per muffin") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = muffinsSold,
                onValueChange = { muffinsSold = it },
                label = { Text("Muffins sold") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = cakePrice,
                onValueChange = { cakePrice = it },
                label = { Text("Price per cake") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = cakesSold,
                onValueChange = { cakesSold = it },
                label = { Text("Cakes sold") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "--- Bakery Daily Revenue ---", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Cookies: ${currencySymbol}$cookieRevenue")
            Text(text = "Muffins: ${currencySymbol}$muffinRevenue")
            Text(text = "Cakes:   ${currencySymbol}$cakeRevenue")
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Total Revenue: ${currencySymbol}$totalRevenue",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}