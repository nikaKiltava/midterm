package com.example.midterm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import com.example.midtermapp.R

class MyCartActivity : AppCompatActivity() {

    private var quantity = 1
    private var unitPrice = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        val txtQuantity = findViewById<TextView>(R.id.txtQuantity)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)
        val btnPlus = findViewById<ImageButton>(R.id.btnPlus)
        val btnMinus = findViewById<ImageButton>(R.id.btnMinus)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        unitPrice = intent.getIntExtra("price", 0)

        txtQuantity.text = quantity.toString()
        txtTotal.text = "Total: $${unitPrice * quantity}"

        btnPlus.setOnClickListener {
            quantity++
            txtQuantity.text = quantity.toString()
            txtTotal.text = "Total: $${unitPrice * quantity}"
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                txtQuantity.text = quantity.toString()
                txtTotal.text = "Total: $${unitPrice * quantity}"
            }
        }

        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessfullyActivity::class.java)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish() // Goes back to ProductActivity
        }
    }
}