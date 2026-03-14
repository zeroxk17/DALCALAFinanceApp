package com.example.dalcalafinanceapp.models

import androidx.compose.ui.graphics.Color

data class SummaryCard(
    val title: String,
    val amount: Double,
    val backgroundColor: Color
)

val summaryCardList = listOf(
    SummaryCard(
        title = "Actividad\nde la Semana",
        amount = 0.0,
        backgroundColor = Color(0xFFD6EAE0)  // verde menta suave
    ),
    SummaryCard(
        title = "Ventas",
        amount = 280.99,
        backgroundColor = Color(0xFFF5EDE3)  // beige cálido
    ),
    SummaryCard(
        title = "Ganancias",
        amount = 280.99,
        backgroundColor = Color(0xFFE3E0F5)  // lavanda suave
    ))