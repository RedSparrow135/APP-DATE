package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.Profile
import com.example.app_date.domain.repository.ProfileRepository

class UpdateProfile(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(profile: Profile) {
        profileRepository.updateProfile(profile)
    }
}