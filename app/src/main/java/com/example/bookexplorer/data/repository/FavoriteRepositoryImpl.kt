package com.example.bookexplorer.data.repository

import com.example.bookexplorer.domain.model.Book
import com.example.bookexplorer.domain.repository.FavoriteRepository

class FavoriteRepositoryImpl : FavoriteRepository {
    override suspend fun getFavoriteBooks(): List<Book> {
        TODO("Not yet implemented")
    }

    override suspend fun addFavorite(book: Book) {
        TODO("Not yet implemented")
    }

    override suspend fun removeFavorite(bookId: String) {
        TODO("Not yet implemented")
    }

}