package com.example.bookexplorer.ui.booklist

import com.example.bookexplorer.domain.model.Book

sealed class BookListUiState {
    object Loading : BookListUiState()
    data class Success(val books: List<Book>) : BookListUiState()
    data class Error(val message: String) : BookListUiState()
    object Empty : BookListUiState()
}