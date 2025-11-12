package com.example.midterm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.midtermapp.R

class ProductActivity : AppCompatActivity() {

    private val productPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val txtPrice = findViewById<TextView>(R.id.txtPrice)
        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)

        txtPrice.text = "$${productPrice}"

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("price", productPrice)
            startActivity(intent)
        }
    }
}