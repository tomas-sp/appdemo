package com.example.shopdemo.model

// Domain models for the demo shop.

data class Money(val cents: Long) {
    operator fun plus(other: Money) = Money(cents + other.cents)
    fun format(): String = "$%.2f".format(cents / 100.0)
}

data class Address(
    val street: String,
    val city: String,
    val zipCode: String,
)

data class User(
    val id: String,
    val name: String,
    val isGuest: Boolean,
    val shippingAddress: Address?,   // null for guest checkouts
)

data class CartItem(
    val sku: String,
    val title: String,
    val unitPrice: Money,
    val quantity: Int,
)
