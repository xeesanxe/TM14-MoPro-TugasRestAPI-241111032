package com.example.inventorymobile

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvDetail: TextView = findViewById(R.id.tvDetail)
        val barang = intent.getSerializableExtra("DATA_BARANG") as? Barang

        barang?.let {
            tvDetail.text = """
                Nama Barang: ${it.nama_barang}
                Kategori: ${it.kategori}
                Stok: ${it.stok}
                Harga: Rp ${it.harga}
                Deskripsi: ${it.deskripsi}
            """.trimIndent()
        }
    }
}