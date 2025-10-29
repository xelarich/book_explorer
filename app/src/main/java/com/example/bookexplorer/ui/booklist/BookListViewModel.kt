package com.example.bookexplorer.ui.booklist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookexplorer.domain.model.Book
import com.example.bookexplorer.domain.repository.BookListRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class BookListViewModel(
    private val repository: BookListRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<BookListUiState>(BookListUiState.Loading)
    val uiState: StateFlow<BookListUiState> = _uiState

    fun handleIntent(intent: BookListIntent) {
        when (intent) {
            is BookListIntent.Refresh -> fetchBooks()
            is BookListIntent.Search -> fetchBooks(intent.query)
        }
    }

    fun fetchBooks(query: String? = null) {
        viewModelScope.launch {
            _uiState.value = BookListUiState.Loading
             delay (5000)

            try {
                val books = if (query.isNullOrBlank()) {
                    repository.getBooks()
                } else {
                    repository.searchBooks(query)
                }

                _uiState.value = if (books.isEmpty()) {
                    BookListUiState.Empty
                } else {
                    BookListUiState.Success(books)
                }
            } catch (e: Exception) {
                _uiState.value = BookListUiState.Error(e.message ?: "Erreur inconnue")
            }
        }
    }

    fun toggleFavorite(book: Book) {
        viewModelScope.launch {
            repository.toggleFavorite(book)
            fetchBooks() // recharger la liste
        }
    }
}
