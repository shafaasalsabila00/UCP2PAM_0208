package com.example.ternakku.data.repository

import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.remote.ApiService
import org.json.JSONObject
import retrofit2.HttpException
import retrofit2.Response

class AuthRepository(private val api: ApiService) {

    suspend fun login(email: String, password: String): Result<LoginResponse> {
        return try {
            val res = api.login(LoginRequest(email, password))
            Result.success(res)
        } catch (e: HttpException) {
            val msg = try {
                JSONObject(e.response()?.errorBody()?.string() ?: "").getString("message")
            } catch (ex: Exception) {
                "Login gagal"
            }
            Result.failure(Exception(msg))
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Tidak dapat terhubung ke server"))
        }
    }
}