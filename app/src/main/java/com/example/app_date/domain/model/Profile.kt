package com.example.app_date.domain.model

data class Profile(
    val id: String,
    val userId: String,

    // Datos básicos
    val name: String,
    val birthDate: Long,
    val gender: Gender,
    val sexuality: Sexuality,
    val zodiacSign: ZodiacSign,

    // Contenido visual
    val photos: List<Photo> = emptyList(),

    // Texto libre
    val bio: String? = null,
    val nonNegotiables: String? = null,

    // Intereses
    val interests: List<Interest> = emptyList(),

    // Datos sociales
    val jobTitle: String? = null,
    val education: String? = null,

    // Ubicación
    val city: String? = null,
    val country: String? = null,

    // Estado del perfil
    val isProfileComplete: Boolean = false,
    val profileStrength: Int = 0,

    // Metadata
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)