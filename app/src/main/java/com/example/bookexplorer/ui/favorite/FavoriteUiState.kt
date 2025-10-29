package com.example.bookexplorer.ui.favorite

import com.example.bookexplorer.domain.model.Book

sealed class FavoriteUiState {
    object Loading : FavoriteUiState()
    data class Success(val favoriteBooks: List<Book>) : FavoriteUiState()
    data class Error(val message: String) : FavoriteUiState()
    object Empty : FavoriteUiState()
}