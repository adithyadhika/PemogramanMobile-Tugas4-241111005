package com.example.tugasmandiri_dhika

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListProdukActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_product)

        val tvListTitle = findViewById<TextView>(R.id.tvListTitle)
        tvListTitle.text = "Daftar Produk"

        val rvData = findViewById<RecyclerView>(R.id.rvData)
        rvData.layoutManager = LinearLayoutManager(this)

        // Data Produk Statis (Hardcoded)
        val listProduk = listOf(
            Produk(1, "Laptop ASUS ROG", "Rp 15.000.000", "Stok: 5 | Kondisi: Baru"),
            Produk(2, "Mouse Logitech G502", "Rp 800.000", "Stok: 20 | Kondisi: Baru"),
            Produk(3, "Keyboard Mechanical Keychron", "Rp 1.500.000", "Stok: 10 | Kondisi: Baru"),
            Produk(4, "Monitor LG 24 Inch", "Rp 2.000.000", "Stok: 8 | Kondisi: Baru")
        )

        rvData.adapter = ProdukAdapter(listProduk)
    }
}