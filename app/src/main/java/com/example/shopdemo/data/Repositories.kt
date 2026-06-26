package com.example.shopdemo.data

import com.example.shopdemo.model.User

object UserRepository {
    // Causa raíz del bug #1: el invitado se crea SIN dirección (null).
    fun currentUser(): User {
        return User(name = "Guest", isGuest = true, shippingAddress = null)
    }
}

