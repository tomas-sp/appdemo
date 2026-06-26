package com.example.shopdemo

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnCheckoutGuest = findViewById<Button>(R.id.btnCheckoutGuest)

        btnRegister.setOnClickListener {
            Toast.makeText(this, "Función no disponible en el demo", Toast.LENGTH_SHORT).show()
        }


        btnCheckoutGuest.setOnClickListener {
            onCheckoutClicked()
        }
    }

    private fun onCheckoutClicked() {
        com.example.shopdemo.checkout.CheckoutService().computeTotal()
    }
}