package com.example.tugasmandiri_dhika

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val cardProduk = findViewById<MaterialCardView>(R.id.cardProduk)
        val cardKategori = findViewById<MaterialCardView>(R.id.cardKategori)

        // Ambil data username dari intent
        val username = intent.getStringExtra("USERNAME_KEY")
        if (username != null) {
            tvUsername.text = username
        }

        // 1. Intent: Jika Menu Produk Diklik -> Buka ListProdukActivity
        cardProduk.setOnClickListener {
            val intent = Intent(this, ListProdukActivity::class.java)
            startActivity(intent)
        }

        // 2. Intent: Jika Menu Kategori Diklik -> Buka ListKategoriActivity
        cardKategori.setOnClickListener {
            // Asumsi ada ListKategoriActivity, jika belum ada bisa disesuaikan
            val intent = Intent(this, ListKategoriActivity::class.java)
            startActivity(intent)
        }
    }
}