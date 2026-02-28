package com.example.app_date.domain.repository

import com.example.app_date.domain.model.Match
import com.example.app_date.domain.model.SwipeAction

interface MatchRepository {
    suspend fun swipe(
        fromUserId: String,
        toUserId: String,
        action: SwipeAction
    ): Match?
}