package com.example.ternakku.data.repository

import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.data.model.*
import com.example.ternakku.data.remote.RetrofitClient
import org.json.JSONObject
import retrofit2.HttpException

class HewanRepository(sessionManager: SessionManager) {
    private val api = RetrofitClient.create(sessionManager)

    private fun errMsg(e: Exception): String = when (e) {
        is HttpException -> try {
            JSONObject(e.response()?.errorBody()?.string() ?: "").getString("message")
        } catch (x: Exception) { "Terjadi kesalahan (${e.code()})" }
        else -> e.message ?: "Gagal terhubung ke server"
    }

    private suspend fun <T> safe(block: suspend () -> T): Result<T> =
        try { Result.success(block()) } catch (e: Exception) { Result.failure(Exception(errMsg(e))) }

    suspend fun getAll() = safe { api.getHewan().data ?: emptyList() }
    suspend fun getById(id: Int) = safe { api.getHewanById(id).data ?: throw Exception("Data tidak ditemukan") }
    suspend fun create(req: HewanRequest) = safe { api.createHewan(req).message ?: "Berhasil" }
    suspend fun update(id: Int, req: HewanRequest) = safe { api.updateHewan(id, req).message ?: "Berhasil" }
    suspend fun delete(id: Int) = safe { api.deleteHewan(id).message ?: "Berhasil" }
}