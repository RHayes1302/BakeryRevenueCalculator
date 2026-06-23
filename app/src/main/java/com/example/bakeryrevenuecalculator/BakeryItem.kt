package com.example.bakeryrevenuecalculator

data class BakeryItem(
    val name: String,
    val sold: Double,
    val price: Double
) {
    fun revenue(): Double {
        return sold * price
    }
}