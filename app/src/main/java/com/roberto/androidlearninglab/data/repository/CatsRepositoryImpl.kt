package com.roberto.androidlearninglab.data.repository

import com.roberto.androidlearninglab.model.Cat
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.milliseconds

class CatsRepositoryImpl: CatsRepository {

    private val json = Json {
        ignoreUnknownKeys = true
    }
    override suspend fun fetchCats(
        skip: Int,
        limit: Int
    ): List<Cat> {

        //Local get
        delay(1000)

        val cats = json.decodeFromString<List<Cat>>(localResponse)

        //simulate pagination
        return cats
            .drop(skip)//skip elements
            .take(limit)//take only what argument passed
    }

    override fun fetchCatsFlow(
        skip: Int,
        limit: Int
    ): Flow<List<Cat>> = flow {
        //Real API fetch
        val cats = fetchCats(
            skip = skip,
            limit = limit
        )

        emit(cats)
    }

    companion object {
        private val localResponse = """
            [
                {
                    "id": "cat001",
                    "tags": ["cute", "sleeping"],
                    "mimetype": "image/jpeg",
                    "created_at": "2026-01-01T10:00:00Z"
                },
                {
                    "id": "cat002",
                    "tags": ["funny"],
                    "mimetype": "image/png",
                    "created_at": "2026-01-02T10:00:00Z"
                },
                {
                    "id": "cat003",
                    "tags": ["orange"],
                    "mimetype": "image/jpeg",
                    "created_at": "2026-01-03T10:00:00Z"
                },
                {
                    "id": "cat004",
                    "tags": ["sleeping", "cute"],
                    "mimetype": "image/jpeg",
                    "created_at": "2026-01-04T10:00:00Z"
                }
            ]
        """.trimIndent()
    }
}