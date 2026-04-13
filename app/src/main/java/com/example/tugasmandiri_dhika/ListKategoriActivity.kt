package com.example.tugasmandiri_dhika

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListKategoriActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_product)

        val tvListTitle = findViewById<TextView>(R.id.tvListTitle)
        tvListTitle.text = "Kategori Barang"

        val rvData = findViewById<RecyclerView>(R.id.rvData)
        rvData.layoutManager = LinearLayoutManager(this)

        // Data Kategori Statis (Hardcoded)
        val listKategori = listOf(
            Kategori(1, "Laptop & PC", "Berisi komputer desktop dan laptop."),
            Kategori(2, "Aksesoris", "Mouse, keyboard, headset, dll."),
            Kategori(3, "Komponen PC", "VGA, RAM, Processor, Motherboard.")
        )

        rvData.adapter = KategoriAdapter(listKategori)
    }
}