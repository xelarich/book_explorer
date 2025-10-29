package com.example.bookexplorer.ui.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookexplorer.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FavoriteUiState>(FavoriteUiState.Loading)
    val uiState: StateFlow<FavoriteUiState> = _uiState

    fun loadFavoriteBooks() {
        _uiState.value = FavoriteUiState.Loading
        viewModelScope.launch {
            try {
                val favoriteBooks = favoriteRepository.getFavoriteBooks()
                _uiState.value = if (favoriteBooks.isEmpty()) {
                    FavoriteUiState.Empty
                } else {
                    FavoriteUiState.Success(favoriteBooks)
                }

            } catch (e: Exception) {
                _uiState.value = FavoriteUiState.Error(e.message ?: "Erreur inconnue")
            }
        }
    }

}