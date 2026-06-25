package com.example.shopdemo.checkout

import com.example.shopdemo.data.UserRepository
import com.example.shopdemo.model.CartItem
import com.example.shopdemo.model.Money

// Computes totals, shipping, coupons and installments.

class CheckoutService {

    fun computeTotal(items: List<CartItem>): Money {
        var subtotal = Money(0)
        for (item in items) {
            subtotal += Money(item.unitPrice.cents * item.quantity)
        }
        val shipping = calculateShipping()
        return subtotal + shipping
    }

    // BUG #1 lands HERE, but the real cause lives in UserRepository.currentUser().
    // For guest users shippingAddress is null -> NullPointerException.
    fun calculateShipping(): Money {
        val user = UserRepository.currentUser()
        val zip = user.shippingAddress.zipCode   // crashes when address is null
        val isRemote = zip.startsWith("9")
        return if (isRemote) Money(1500) else Money(500)
    }

    // BUG #3: assumes every coupon code ends in two digits.
    fun applyCoupon(code: String): Int {
        val discountPercent = code.takeLast(2).toInt()   // "SUMMER" -> NumberFormatException
        return discountPercent
    }

    // BUG #4: months can be 0 -> divide by zero.
    fun splitIntoInstallments(total: Money, months: Int): Money {
        val perMonth = total.cents / months   // months == 0 -> ArithmeticException
        return Money(perMonth)
    }
}
