package com.ducatti.rickandmortydemo.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ducatti.rickandmortydemo.data.model.Character
import com.ducatti.rickandmortydemo.domain.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharacterRepository,
) : ViewModel() {

    private val _uiState: MutableStateFlow<UiState> = MutableStateFlow(UiState.Idle)
    val uiState: StateFlow<UiState> =
        _uiState
            .onStart { loadCharacters(isInitialLoading = true) }
            .stateIn(viewModelScope, SharingStarted.Lazily, UiState.Idle)

    private fun loadCharacters(isInitialLoading: Boolean = false) {
        viewModelScope.launch {
            if (isInitialLoading) {
                _uiState.value = UiState.Loading
            }

            val previousState = (_uiState.value as? UiState.Success)
            val previousPaginationState = previousState?.paginationState
            val call = when {
                isInitialLoading -> repository.getCharacters()
                previousPaginationState is PaginationState.HasMorePages -> {
                    _uiState.value = previousState.copy(isPaging = true)
                    repository.getCharacters(previousPaginationState.nextUrl)
                }

                else -> return@launch
            }
            // Just to add more time to see it in action
            delay(1000)
            call.fold(
                onSuccess = { result ->
                    val newPaginationState = if (result.nextUrl != null) {
                        PaginationState.HasMorePages(result.nextUrl)
                    } else {
                        PaginationState.LastPage
                    }
                    _uiState.value = UiState.Success(
                        characters = previousState?.characters.orEmpty() + result.characters,
                        paginationState = newPaginationState
                    )
                },
                onFailure = { error ->
                    _uiState.value = UiState.Error(error.message)
                }
            )
        }
    }

    fun loadMoreCharacters() {
        loadCharacters()
    }

    fun retry() {
        // Forces it to refresh on errors (ideally we would check the pagination)
        loadCharacters(isInitialLoading = true)
    }

    sealed interface UiState {
        data object Idle : UiState
        data class Success(
            val characters: List<Character> = emptyList(),
            val isPaging: Boolean = false,
            val paginationState: PaginationState = PaginationState.LastPage
        ) : UiState

        data object Loading : UiState
        data class Error(val message: String?) : UiState
    }

    sealed interface PaginationState {
        data class HasMorePages(val nextUrl: String) : PaginationState
        data object LastPage : PaginationState
    }
}
