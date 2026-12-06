// ApiService.kt  (minimal, supaya RetrofitClient bisa dibuat)
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.*
import retrofit2.http.*

interface ApiService {
    @POST("api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("api/v1/hewan")
    suspend fun getHewan(): ApiResponse<List<Hewan>>

    @GET("api/v1/hewan/{id}")
    suspend fun getHewanById(@Path("id") id: Int): ApiResponse<Hewan>

    @POST("api/v1/hewan")
    suspend fun createHewan(@Body body: HewanRequest): ApiResponse<Hewan>

    @PUT("api/v1/hewan/{id}")
    suspend fun updateHewan(@Path("id") id: Int, @Body body: HewanRequest): ApiResponse<Hewan>

    @DELETE("api/v1/hewan/{id}")
    suspend fun deleteHewan(@Path("id") id: Int): ApiResponse<Unit>

}