package com.bookshelf

import com.bookshelf.data.Book
import com.bookshelf.ui.theme.SearchUiState
import com.bookshelf.ui.theme.SearchViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchTest {

    @get:Rule
    val coroutineRule = CoroutineTestRule()

    private val hungerGames = Book(id = "1", title = "The Hunger Games", author = "Katniss Everdeen", coverUrl = null)

    @Test
    fun startsIdle() {
        val viewModel = SearchViewModel(FakeBookRepository())
        assertEquals(SearchUiState.Idle, viewModel.uiState.value)
    }

    @Test
    fun search_loadingThenSuccess() = runTest {
        val repo = FakeBookRepository()
        repo.results = listOf(hungerGames)
        val viewModel = SearchViewModel(repo)

        viewModel.search("hunger games")
        assertEquals(SearchUiState.Loading, viewModel.uiState.value)

        advanceUntilIdle()
        assertEquals(SearchUiState.Success(listOf(hungerGames)), viewModel.uiState.value)
    }

    @Test
    fun search_offline_showsError() = runTest {
        val repo = FakeBookRepository()
        repo.fail = true
        val viewModel = SearchViewModel(repo)

        viewModel.search("hunger games")
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value is SearchUiState.Error)
    }
}
//all the test pass successfully