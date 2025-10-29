package com.example.bookexplorer.domain.repository

import com.example.bookexplorer.domain.model.Book

interface FavoriteRepository {
    suspend fun getFavoriteBooks(): List<Book>
    suspend fun addFavorite(book: Book)
    suspend fun removeFavorite(bookId: String)
}