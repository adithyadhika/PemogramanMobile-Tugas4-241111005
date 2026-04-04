package com.example.tugasmandiri_dhika

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvUsername = findViewById<TextView>(R.id.tvDisplayUsername)

        // Menerima data dari Intent
        val username = intent.getStringExtra("USERNAME_KEY")

        // Menampilkan data
        tvUsername.text = username ?: "Pengguna"
    }
}