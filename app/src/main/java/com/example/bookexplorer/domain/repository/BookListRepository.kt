package com.example.bookexplorer.domain.repository

import com.example.bookexplorer.domain.model.Book

interface BookListRepository {
    suspend fun getBooks(): List<Book>
    suspend fun searchBooks(query: String): List<Book>
    suspend fun toggleFavorite(book: Book)
}