package com.roberto.androidlearninglab.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Cat (
    val id: String,
    val tags: List<String> = emptyList(),
    val mimeType: String? = null,

    @SerialName("created_at")
    val createdAt: String? = null
) {
    val imageUrl: String
        get() = "https://cataas.com/cat/$id"
}