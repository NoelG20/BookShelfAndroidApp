package com.bookshelf.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext


interface BookRepository {
    val allBooks: Flow<List<Book>>

    suspend fun searchBooks(query: String): List<Book>
    suspend fun insert(book: Book)
    suspend fun update(book: Book)
    suspend fun delete(book: Book)
}

class BookRepositoryImpl(
    private val api: BookApiService,
    private val dao: BookDao
) : BookRepository {

    // saves books
    override val allBooks: Flow<List<Book>> = dao.getAllBooksFlow()


    override suspend fun searchBooks(query: String): List<Book> {
        val response = api.searchBooks(query)
        val books = response.docs.map { toBook(it) }
        return books.distinctBy { it.id }
    }

    override suspend fun insert(book: Book) {
        withContext(Dispatchers.IO) {
            dao.insertBook(book)
        }
    }

    override suspend fun update(book: Book) {
        withContext(Dispatchers.IO) {
            dao.updateBook(book)
        }
    }

    override suspend fun delete(book: Book) {
        withContext(Dispatchers.IO) {
            dao.deleteBook(book)
        }
    }

    // first author only
    private fun toBook(dto: BookDto): Book {
        val author = if (dto.authorNames.isEmpty()) "Unknown author" else dto.authorNames[0]
        val coverUrl = if (dto.coverId == null)
            null else "https://covers.openlibrary.org/b/id/${dto.coverId}-M.jpg"
        return Book(id = dto.key, title = dto.title, author = author, coverUrl = coverUrl)
    }
}