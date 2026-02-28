package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.Match
import com.example.app_date.domain.model.SwipeAction
import com.example.app_date.domain.repository.MatchRepository

class LikeProfile(
    private val matchRepository: MatchRepository
) {
    suspend operator fun invoke(
        fromUserId: String,
        toUserId: String
    ): Match? {
        return matchRepository.swipe(
            fromUserId = fromUserId,
            toUserId = toUserId,
            action = SwipeAction.LIKE
        )
    }
}