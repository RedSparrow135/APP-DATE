package com.example.app_date.domain.repository

import com.example.app_date.domain.model.User

interface AuthRepository {
    suspend fun getCurrentUser(): User?
}