package com.pdmcourse2026.basictemplate.model

data class Opcion (
    val id: Int,
    val name: String,
    val imageUrl: String,
    val votes: Int,
    val questionId: Int
)