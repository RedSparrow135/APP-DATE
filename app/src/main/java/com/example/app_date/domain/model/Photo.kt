package com.example.app_date.domain.model

data class Photo(
    val id: String,
    val url: String,
    val isMain: Boolean = false,
    val order: Int = 0
)