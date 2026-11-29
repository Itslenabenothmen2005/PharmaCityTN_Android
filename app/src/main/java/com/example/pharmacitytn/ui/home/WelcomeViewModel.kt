package com.example.pharmacitytn.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacitytn.ui.components.StatusTone
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class DemoStatus(val label: String, val tone: StatusTone) {
    Deposee("Déposée", StatusTone.Neutral),
    DossierVerifie("Dossier vérifié", StatusTone.Neutral),
    TransmiseCnam("Transmise à la CNAM", StatusTone.Neutral),
    Acceptee("Acceptée", StatusTone.Positive),
    Commandee("Commandée", StatusTone.Neutral),
    Arrivee("Arrivée", StatusTone.Positive),
    Retiree("Retirée", StatusTone.Positive)
}

sealed interface WelcomeUiState {
    data object Loading : WelcomeUiState
    data class Success(val status: DemoStatus) : WelcomeUiState
    data class Error(val message: String) : WelcomeUiState
}

@HiltViewModel
class WelcomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<WelcomeUiState>(WelcomeUiState.Loading)
    val uiState: StateFlow<WelcomeUiState> = _uiState.asStateFlow()

    private var loadAttempts = 0

    init {
        loadStatus()
    }

    fun onRetryClick() {
        loadStatus()
    }

    fun onNextStatusClick() {
        _uiState.update { state ->
            if (state is WelcomeUiState.Success) {
                val allStatuses = DemoStatus.entries
                val nextIndex = (state.status.ordinal + 1) % allStatuses.size
                WelcomeUiState.Success(allStatuses[nextIndex])
            } else {
                state
            }
        }
    }

    private fun loadStatus() {
        viewModelScope.launch {
            _uiState.value = WelcomeUiState.Loading
            loadAttempts++
            delay(1500)
            _uiState.value = if (loadAttempts == 1) {
                WelcomeUiState.Error("Impossible de charger le statut (erreur simulée).")
            } else {
                WelcomeUiState.Success(DemoStatus.Deposee)
            }
        }
    }
}