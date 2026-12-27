package com.roberto.androidlearninglab.ui.catas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.roberto.androidlearninglab.data.repository.CatsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.compose
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatsViewModel(
    private val repository: CatsRepository
): ViewModel() {
    private val pageSize = 4

    private val _uiState = MutableStateFlow(CatsUiState())

    val uiState: StateFlow<CatsUiState> = _uiState.asStateFlow()

    fun fetchNextPageAsync() {

        if (_uiState.value.isLoading) return

        val currentSkip = _uiState.value.currentSkip

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                val cats = repository.fetchCats(
                    skip = currentSkip,
                    limit = pageSize
                )

                _uiState.update {
                    it.copy(
                        cats = it.cats + cats,
                        currentSkip = currentSkip + cats.size,
                        isLoading = false
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = exception.message ?:"Unable to fetch cats"
                    )
                }
            }
        }
    }

    fun fetchNextPageFlow() {

        if (_uiState.value.isLoading) return

        val currentSkip = _uiState.value.currentSkip

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                repository.fetchCatsFlow(
                    skip = currentSkip,
                    limit = pageSize
                ).collect { cats ->

                    _uiState.update {
                        it.copy(
                            cats = it.cats + cats,
                            currentSkip = currentSkip + cats.size,
                            isLoading = false
                        )
                    }
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = exception.message ?:"Unable to fetch cats flow"
                    )
                }
            }

        }
    }
}