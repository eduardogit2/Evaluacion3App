package com.example.evaluacion3app.data

import com.example.evaluacion3app.model.Producto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("chalalo1533/ServicioRest/refs/heads/master/productos.json")
    suspend fun obtenerProductos(): List<Producto>
}

object RetrofitInstance {
    private const val BASE_URL = "https://raw.githubusercontent.com/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}