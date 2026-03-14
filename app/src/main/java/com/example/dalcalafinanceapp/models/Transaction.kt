package com.example.dalcalafinanceapp.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

data class Transaction(
    val id: Int,
    val storeName: String,
    val category: String,
    val amount: Double,
    val time: String,
    val icon: ImageVector = Icons.Default.ShoppingCart
)

val transactionList = listOf(
    Transaction(
        id = 1,
        storeName = "Supermarket",
        category = "Groceries",
        amount = -45.99,
        time = "10:30 AM"
    ),
    Transaction(
        id = 2,
        storeName = "Gas Station",
        category = "Fuel",
        amount = -30.5,
        time = "12:15 PM"
    ),
    Transaction(
        id = 3,
        storeName = "Coffee Shop",
        category = "Food & Drinks",
        amount = -5.75,
        time = "8:00 AM"
    ),
    Transaction(
        id = 4,
        storeName = "Electronics Store",
        category = "Electronics",
        amount = -120.0,
        time = "3:45 PM"
    ),
    Transaction(
        id = 5,
        storeName = "Bookstore",
        category = "Books",
        amount = -25.99,
        time = "2:00 PM"
    ),
    Transaction(
        id = 6,
        storeName = "Restaurant",
        category = "Dining",
        amount = -60.0,
        time = "7:30 PM"
    ),
    Transaction(
        id = 7,
        storeName = "Apple Store",
        category = "Electronics",
        amount = -10055.0,
        time = "5:30 PM"
    ),
    Transaction(
        id = 8,
        storeName = "paying",
        category = "reward",
        amount = 1000.0,
        time = "7:30 PM"
    )
)