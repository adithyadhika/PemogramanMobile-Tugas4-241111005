package com.example.tugasmandiri_dhika

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class KategoriAdapter(private val listKategori: List<Kategori>) : RecyclerView.Adapter<KategoriAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.tvJudul)
        val tvHarga: TextView = view.findViewById(R.id.tvHarga)
        val tvDeskripsi: TextView = view.findViewById(R.id.tvDeskripsi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val kategori = listKategori[position]
        holder.tvJudul.text = kategori.namaKategori
        // Kategori doesn't use the price field, so hide it
        holder.tvHarga.visibility = View.GONE
        holder.tvDeskripsi.text = kategori.deskripsi
    }

    override fun getItemCount(): Int = listKategori.size
}