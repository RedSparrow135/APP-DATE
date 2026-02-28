package com.example.app_date.domain.usecase

import com.example.app_date.domain.model.SwipeAction
import com.example.app_date.domain.repository.MatchRepository

class DislikeProfile(
    private val matchRepository: MatchRepository
) {
    suspend operator fun invoke(
        fromUserId: String,
        toUserId: String
    ) {
        matchRepository.swipe(
            fromUserId = fromUserId,
            toUserId = toUserId,
            action = SwipeAction.DISLIKE
        )
    }
}