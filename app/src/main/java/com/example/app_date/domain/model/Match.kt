package com.example.app_date.domain.model


data class Match(
    val id: String,
    val userId1: String,
    val userId2: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)