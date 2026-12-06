package com.bookshelf

import com.bookshelf.data.Book
import com.bookshelf.data.BookRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds

class FakeBookRepository : BookRepository {

    private val saved = MutableStateFlow<List<Book>>(emptyList())
    override val allBooks: Flow<List<Book>> = saved


    var results: List<Book> = emptyList()
    var fail = false

    override suspend fun searchBooks(query: String): List<Book> {
        delay(1000.milliseconds)
        if (fail) {
            throw IOException("No internet")
        }
        return results
    }

    override suspend fun insert(book: Book) {
        saved.value += book
    }

    override suspend fun update(book: Book) {
        saved.value = saved.value.map {
            if (it.id == book.id) {
                book
            } else {
                it
            }
        }
    }

    override suspend fun delete(book: Book) {
        saved.value -= book
    }
}