package com.example.proyectogrupo01.DataClass

data class Result(
    val id: Long,
    val title: String,
    val authors: List<Author>,
    val summaries: List<String>,
    val editors: List<Any?>,
    val translators: List<Author>,
    val subjects: List<String>,
    val bookshelves: List<String>,
    val languages: List<Language>,
    val copyright: Boolean,
    val mediaType: MediaType,
    val formats: Formats,
    val downloadCount: Long
)
