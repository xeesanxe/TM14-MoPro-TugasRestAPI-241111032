package com.example.inventorymobile

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val viewModel: BarangViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView: ListView = findViewById(R.id.listView)
        viewModel.fetchBarang()

        viewModel.listBarang.observe(this) { dataBarang ->
            if (dataBarang != null) {
                if (dataBarang.isEmpty()) {
                    android.widget.Toast.makeText(this, "Data kosong", android.widget.Toast.LENGTH_SHORT).show()
                }
                // Ambil namanya aja buat list awal
                val namaBarangList = dataBarang.map { it.nama_barang }
                val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, namaBarangList)
                listView.adapter = adapter

                // Aksi kalau diklik, kirim seluruh data barang ke halaman detail
                listView.setOnItemClickListener { _, _, position, _ ->
                    val barangDipilih = dataBarang[position]
                    val intent = Intent(this, DetailActivity::class.java)
                    intent.putExtra("DATA_BARANG", barangDipilih)
                    startActivity(intent)
                }
            }
        }

        viewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                android.widget.Toast.makeText(this, "Error: $errorMessage", android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }
}