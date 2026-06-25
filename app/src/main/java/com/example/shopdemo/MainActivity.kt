package com.example.shopdemo

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.shopdemo.checkout.CheckoutService
import com.example.shopdemo.data.CartRepository
import com.example.shopdemo.model.Money
import com.google.firebase.crashlytics.FirebaseCrashlytics

// Each button deliberately triggers a different crash so we can test
// the crash-analysis pipeline against known root causes.

class MainActivity : AppCompatActivity() {

    private val checkout = CheckoutService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Extra context that shows up in the Crashlytics report.
        FirebaseCrashlytics.getInstance().setCustomKey("screen", "checkout")

        findViewById<Button>(R.id.btnCheckout).setOnClickListener { onCheckoutClicked() }
        findViewById<Button>(R.id.btnRemoveItem).setOnClickListener { onRemoveItemClicked() }
        findViewById<Button>(R.id.btnApplyCoupon).setOnClickListener { onApplyCouponClicked() }
        findViewById<Button>(R.id.btnInstallments).setOnClickListener { onInstallmentsClicked() }
    }

    // Triggers bug #1 (NullPointerException) via a guest checkout.
    private fun onCheckoutClicked() {
        val total = checkout.computeTotal(CartRepository.allItems())
        showTotal(total)
    }

    // Triggers bug #2 (IndexOutOfBoundsException): stale index.
    private fun onRemoveItemClicked() {
        val selectedIndex = 5   // user had 6 items on screen, only 2 remain in cart
        val item = CartRepository.getItemAt(selectedIndex)
        showMessage("Removed ${item.title}")
    }

    // Triggers bug #3 (NumberFormatException): non-numeric coupon.
    private fun onApplyCouponClicked() {
        val percent = checkout.applyCoupon("SUMMER")
        showMessage("Applied $percent% off")
    }

    // Triggers bug #4 (ArithmeticException): zero installments.
    private fun onInstallmentsClicked() {
        val perMonth = checkout.splitIntoInstallments(Money(12000), 0)
        showTotal(perMonth)
    }

    private fun showTotal(money: Money) { /* update the UI */ }
    private fun showMessage(text: String) { /* update the UI */ }
}
