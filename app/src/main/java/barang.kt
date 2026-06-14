package com.example.inventorymobile

import java.io.Serializable

data class Barang(
    val id: Int,
    val nama_barang: String,
    val kategori: String,
    val stok: Int,
    val harga: Int,
    val deskripsi: String
) : Serializable

data class BarangResponse(
    val success: Boolean,
    val message: String,
    val data: List<Barang>
)