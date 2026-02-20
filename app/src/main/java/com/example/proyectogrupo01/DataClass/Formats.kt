package com.example.proyectogrupo01.DataClass

data class Formats(
    val textHTML: String,
    val applicationEpubZip: String,
    val applicationXMobipocketEbook: String,
    val applicationRDFXML: String,
    val imageJPEG: String,
    val applicationOctetStream: String,
    val textPlainCharsetUTF8: String? = null,
    val textPlainCharsetUsASCII: String? = null,
    val textHTMLCharsetUTF8: String? = null
)
