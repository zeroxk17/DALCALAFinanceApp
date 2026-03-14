package com.example.dalcalafinanceapp.models

data class User(
    val name: String,
    val balance: Double
)

val currentUser = User(
    name = "Derek",
    balance = 280.99
)
