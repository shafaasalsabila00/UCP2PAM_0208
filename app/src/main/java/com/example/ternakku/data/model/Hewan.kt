package com.example.ternakku.data.model

import com.google.gson.annotations.SerializedName

data class Hewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

data class HewanListResponse(val success: Boolean, val message: String, val data: List<Hewan>?)
data class HewanResponse(val success: Boolean, val message: String, val data: Hewan?)
data class BasicResponse(val success: Boolean, val message: String)