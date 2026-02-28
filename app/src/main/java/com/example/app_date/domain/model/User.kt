package com.example.app_date.domain.model
data class User(
    val id: String,
    val email: String,
    val isVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val lastLogin: Long? = null,
    val isBlocked: Boolean = false
)