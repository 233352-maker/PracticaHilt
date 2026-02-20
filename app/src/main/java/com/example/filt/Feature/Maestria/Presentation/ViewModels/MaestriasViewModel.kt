package com.example.filt.Feature.Maestria.Presentation.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filt.Feature.Maestria.Domain.Usescases.GetMaestriasUseCase
import com.example.filt.Feature.Maestria.Presentation.Screens.MaestriasUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MaestriasViewModel @Inject constructor(
    private val getMaestriasUseCase: GetMaestriasUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(MaestriasUIState())
    val uiState = _uiState.asStateFlow();

    init{
        loadMaestrias()
    }
    private fun loadMaestrias(){
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = getMaestriasUseCase()
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(isLoading = false, posts = list)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )

            }
        }
    }

}