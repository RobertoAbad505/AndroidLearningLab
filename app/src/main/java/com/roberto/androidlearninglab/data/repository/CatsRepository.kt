package com.roberto.androidlearninglab.data.repository

import com.roberto.androidlearninglab.model.Cat
import kotlinx.coroutines.flow.Flow

interface CatsRepository {

    suspend fun fetchCats(
        skip: Int,
        limit: Int
    ): List<Cat>

    fun fetchCatsFlow(
        skip: Int,
        limit: Int
    ): Flow<List<Cat>>
}