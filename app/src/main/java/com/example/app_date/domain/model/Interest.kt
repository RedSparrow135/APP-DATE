package com.example.app_date.domain.model

data class Interest(
    val id: String,
    val name: String,
    val icon: String? = null, // emoji o nombre de icono
    val category: String? = null
)