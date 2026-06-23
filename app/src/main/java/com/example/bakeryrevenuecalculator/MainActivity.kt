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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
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
    val bakeryItems = remember { mutableStateListOf<BakeryItem>() }

    var cookieRevenue by remember { mutableStateOf(0.0) }
    var muffinRevenue by remember { mutableStateOf(0.0) }
    var cakeRevenue by remember { mutableStateOf(0.0) }
    var totalRevenue by remember { mutableStateOf(0.0) }
    var errorMessage by remember { mutableStateOf("") }
    var bestSellingItem by remember { mutableStateOf("") }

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
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Enter the sales information for each product",
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodyMedium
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

            Button(
                onClick = {
                    val cookieP = cookiePrice.toDoubleOrNull()
                    val cookieS = cookiesSold.toDoubleOrNull()
                    val muffinP = muffinPrice.toDoubleOrNull()
                    val muffinS = muffinsSold.toDoubleOrNull()
                    val cakeP = cakePrice.toDoubleOrNull()
                    val cakeS = cakesSold.toDoubleOrNull()

                    if (cookieS == null || cookieP == null ||
                        muffinS == null || muffinP == null ||
                        cakeS == null || cakeP == null
                    ) {
                        errorMessage = "Please enter valid numeric values"
                    } else {
                        errorMessage = ""

                        bakeryItems.clear()
                        bakeryItems.add(BakeryItem("Cookie", cookieS, cookieP))
                        bakeryItems.add(BakeryItem("Muffin", muffinS, muffinP))
                        bakeryItems.add(BakeryItem("Cake",   cakeS,   cakeP))

                        cookieRevenue = bakeryItems[0].revenue()
                        muffinRevenue = bakeryItems[1].revenue()
                        cakeRevenue   = bakeryItems[2].revenue()
                        totalRevenue  = bakeryItems.sumOf { it.revenue() }

                        val topItem = bakeryItems.maxByOrNull { it.revenue() }
                        bestSellingItem = topItem?.name ?: ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Revenue")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "--- Daily Revenue Report ---",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (bakeryItems.isEmpty()) {
                        Text("No Report Available Yet")
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                        ) {
                            items(bakeryItems) { item ->
                                Text(
                                    text = "${item.name}: ${currencySymbol}${"%.2f".format(item.revenue())}"
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                        }


                        Spacer(modifier = Modifier.height(12.dp))


                        Text(
                            text = "Best Seller: $bestSellingItem",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF388E3C)
                        )


                        Spacer(modifier = Modifier.height(8.dp))


                        Text(
                            text = "Total Revenue: ${currencySymbol}${"%.2f".format(totalRevenue)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    }
                }
            }
        }
    }

@Preview(showBackground = true)
@Composable
fun BakeryRevenueScreenPreview() {
    BakeryRevenueCalculatorTheme {
        BakeryRevenueCalculator()
    }
}