package com.example.proyectogrupo01

import com.example.proyectogrupo01.DataClass.BooksResponse
import retrofit2.http.GET

interface APIService {
    @GET("/books")
    suspend fun getProcedures(): BooksResponse

}