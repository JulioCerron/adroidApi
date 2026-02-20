package com.example.proyectogrupo01.DataClass

data class BooksResponse(
    val count: Long,
    val next: String,
    val previous: Any? = null,
    val results: List<Result>
)
