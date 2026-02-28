package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.Profile
import com.example.app_date.domain.repository.ProfileRepository

class GetMyProfile(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(userId: String): Profile? {
        return profileRepository.getMyProfile(userId)
    }
}