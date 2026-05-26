package com.skif.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skif.app.domain.model.HomeUserModel
import com.skif.app.domain.usecase.GetUsersUseCase
import com.skif.app.util.network.AppError
import com.skif.app.util.network.DataResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface HomeUiState {
    object Loading : HomeUiState
    data class Success(val users: List<HomeUserModel>) : HomeUiState
    data class Error(val error: AppError) : HomeUiState
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    fun loadUserData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            when (val result = getUsersUseCase()) {
                is DataResult.Success -> {
                    _uiState.value = HomeUiState.Success(result.data)
                }
                is DataResult.Failure -> {
                    _uiState.value = HomeUiState.Error(result.error)
                }
            }
        }
    }
}
