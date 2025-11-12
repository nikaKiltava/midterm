package com.example.midterm

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.example.midtermapp.R

class SuccessfullyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_successfully)

        val txtMessage = findViewById<TextView>(R.id.txtMessage)
        txtMessage.text = "Order Placed Successfully 🎉"
    }
}