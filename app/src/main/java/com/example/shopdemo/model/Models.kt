package com.example.shopdemo.model

data class Address(val city: String, val zipCode: String)

data class User(
    val name: String,
    val isGuest: Boolean,
    val shippingAddress: Address?,
)