package com.example.pharmacitytn.ui.home

import androidx.lifecycle.ViewModel
import com.example.pharmacitytn.ui.components.StatusTone
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class DemoStatus(val label: String, val tone: StatusTone) {
    Deposee("Déposée", StatusTone.Neutral),
    DossierVerifie("Dossier vérifié", StatusTone.Neutral),
    TransmiseCnam("Transmise à la CNAM", StatusTone.Neutral),
    Acceptee("Acceptée", StatusTone.Positive),
    Commandee("Commandée", StatusTone.Neutral),
    Arrivee("Arrivée", StatusTone.Positive),
    Retiree("Retirée", StatusTone.Positive)
}

data class WelcomeUiState(
    val status: DemoStatus = DemoStatus.Deposee
)

class WelcomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(WelcomeUiState())
    val uiState: StateFlow<WelcomeUiState> = _uiState.asStateFlow()

    fun onNextStatusClick() {
        _uiState.update { state ->
            val allStatuses = DemoStatus.entries
            val nextIndex = (state.status.ordinal + 1) % allStatuses.size
            state.copy(status = allStatuses[nextIndex])
        }
    }
}