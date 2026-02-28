package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.Profile
import com.example.app_date.domain.repository.ProfileRepository

class GetProfilesForSwipe(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(currentUserId: String): List<Profile> {
        return profileRepository.getProfilesForSwipe(currentUserId)
    }
}