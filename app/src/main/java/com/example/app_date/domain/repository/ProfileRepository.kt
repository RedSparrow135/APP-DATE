package com.example.app_date.domain.repository

import com.example.app_date.domain.model.Profile

interface ProfileRepository {
    suspend fun getProfilesForSwipe(currentUserId: String): List<Profile>
    suspend fun getMyProfile(userId: String): Profile?
    suspend fun updateProfile(profile: Profile)
}