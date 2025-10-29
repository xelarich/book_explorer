package com.example.bookexplorer.data.repository

import com.example.bookexplorer.domain.model.Book
import com.example.bookexplorer.domain.repository.BookListRepository

class BookListRepositoryImpl : BookListRepository {
    override suspend fun getBooks(): List<Book> {
        //implement a delay to simulate network call
        return listOf(
            //Generate some dummy books
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "2",
                title = "1984",
                author = "George Orwell",
                description = "Un roman dystopique sur un régime totalitaire.",
                imageUrl = "https://example.com/1984.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),
            Book(
                id = "1",
                title = "Le Petit Prince",
                author = "Antoine de Saint-Exupéry",
                description = "Un pilote rencontre un petit prince venu d'une autre planète.",
                imageUrl = "https://example.com/le_petit_prince.jpg"
            ),

        )
    }

    override suspend fun searchBooks(query: String): List<Book> {
        TODO("Not yet implemented")
    }

    override suspend fun toggleFavorite(book: Book) {
        TODO("Not yet implemented")
    }
}