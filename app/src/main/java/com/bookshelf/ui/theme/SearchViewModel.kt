package com.bookshelf.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bookshelf.BookShelfApplication
import com.bookshelf.data.Book
import com.bookshelf.data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface SearchUiState {
    object Idle : SearchUiState
    object Loading : SearchUiState
    data class Success(val books: List<Book>) : SearchUiState
    data class Error(val message: String) : SearchUiState
}

class SearchViewModel(private val repository: BookRepository) : ViewModel() {

    // blank searches
    private val ui_State = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = ui_State.asStateFlow()

    val savedIds: StateFlow<Set<String>> = repository.allBooks
        .map { books -> books.map { it.id }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    fun search(query: String) {
        val text = query.trim()
        if (text.isEmpty()) return // nothing typed, don't bother

        ui_State.value = SearchUiState.Loading

        viewModelScope.launch {
            try {
                val books = repository.searchBooks(text)
                ui_State.value = SearchUiState.Success(books)
            } catch (e: IOException) {
                ui_State.value = SearchUiState.Error("Please try again")
            } catch (e: HttpException) {
                ui_State.value = SearchUiState.Error("Sorry the service is down: ${e.code()}")

            }
        }
    }

    fun addToLibrary(book: Book) {
        viewModelScope.launch {
            repository.insert(book)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = this[APPLICATION_KEY] as BookShelfApplication
                SearchViewModel(application.bookRepository)
            }
        }
    }
}