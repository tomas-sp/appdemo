package com.example.shopdemo.data

import com.example.shopdemo.model.Address
import com.example.shopdemo.model.CartItem
import com.example.shopdemo.model.Money
import com.example.shopdemo.model.User

// Pretends to load data. In a real app this would hit a DB or the network.

object UserRepository {

    // ROOT CAUSE of bug #1: guest users are built with a null shippingAddress.
    // Nothing crashes *here*, but CheckoutService later assumes the address exists.
    fun currentUser(): User {
        return User(
            id = "u_8842",
            name = "Guest",
            isGuest = true,
            shippingAddress = null,
        )
    }

    fun registeredUser(): User {
        return User(
            id = "u_1001",
            name = "Marta",
            isGuest = false,
            shippingAddress = Address("Av. Siempreviva 742", "Springfield", "1010"),
        )
    }
}

object CartRepository {

    private val items = mutableListOf(
        CartItem("SKU-1", "Wireless mouse", Money(2599), 1),
        CartItem("SKU-2", "USB-C cable", Money(899), 2),
    )

    fun allItems(): List<CartItem> = items

    // BUG #2: no bounds check. If the caller passes a stale index -> crash.
    fun getItemAt(index: Int): CartItem {
        return items[index]
    }
}
