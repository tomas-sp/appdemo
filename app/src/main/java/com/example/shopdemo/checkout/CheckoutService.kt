package com.example.shopdemo.checkout

import com.example.shopdemo.data.UserRepository

class CheckoutService {
    fun computeTotal(): Int {
        return calculateShipping()
    }

    // El crash explota acá, pero la causa vive en UserRepository.
    fun calculateShipping(): Int {
        val user = UserRepository.currentUser()
        val zip = user.shippingAddress!!.zipCode   // null -> NullPointerException
        return if (zip.startsWith("9")) 1500 else 500
    }
}