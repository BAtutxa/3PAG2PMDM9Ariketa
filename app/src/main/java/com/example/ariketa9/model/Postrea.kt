package com.example.ariketa9.model

import kotlinx.serialization.Serializable

@Serializable
data class Postrea(
    val irudia:Int,
    val prezioa:Int,
    val produkzioareHasiera:Int
)