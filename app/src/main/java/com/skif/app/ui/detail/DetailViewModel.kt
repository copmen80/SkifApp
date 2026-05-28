package com.skif.app.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skif.app.domain.model.DetailUserModel
import com.skif.app.domain.usecase.GetUserDetailsUseCase
import com.skif.app.util.network.AppError
import com.skif.app.util.network.DataResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DetailUiState {
    object Loading : DetailUiState
    data class Success(val user: DetailUserModel) : DetailUiState
    data class Error(val error: AppError) : DetailUiState
}

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getUserDetailsUseCase: GetUserDetailsUseCase
) : ViewModel() {

    private val userId: String = checkNotNull(savedStateHandle["id"])
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadUserDetails()
    }

    fun retry() {
        loadUserDetails()
    }

    fun loadUserDetails() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            when (val result = getUserDetailsUseCase(userId)) {
                is DataResult.Success -> {
                    _uiState.value = DetailUiState.Success(result.data)
                }

                is DataResult.Failure -> {
                    _uiState.value = DetailUiState.Error(result.error)
                }
            }
        }
    }
}
