package com.roberto.androidlearninglab.ui.catas

import com.roberto.androidlearninglab.model.Cat

data class CatsUiState(
    val cats: List<Cat> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentSkip: Int = 0
)

