package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.Profile

class CalculateProfileStrength {

    operator fun invoke(profile: Profile): Int {
        var score = 0

        if (profile.photos.isNotEmpty()) score += 25
        if (!profile.bio.isNullOrBlank()) score += 20
        if (profile.interests.isNotEmpty()) score += 15
        if (profile.jobTitle != null) score += 10
        if (profile.education != null) score += 10
        if (profile.city != null) score += 10
        if (profile.nonNegotiables != null) score += 10

        return score.coerceIn(0, 100)
    }
}