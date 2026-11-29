package com.example.pharmacitytn.ui.medicines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacitytn.domain.model.AvailabilityStatus
import com.example.pharmacitytn.domain.model.Medicine
import com.example.pharmacitytn.domain.usecase.ComputeAvailabilityStatusUseCase
import com.example.pharmacitytn.domain.usecase.GetMedicinesUseCase
import com.example.pharmacitytn.ui.components.StatusTone
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn


private const val TEMPORARY_PHARMACY_ID = "pharmacy-1"

@HiltViewModel
class MedicineListViewModel @Inject constructor(
    getMedicines: GetMedicinesUseCase,
    private val computeAvailabilityStatus: ComputeAvailabilityStatusUseCase
) : ViewModel() {

    val uiState: StateFlow<MedicineListUiState> = getMedicines(TEMPORARY_PHARMACY_ID)
        .map { medicines -> toSuccessState(medicines) }
        .catch { emit(MedicineListUiState.Error("Impossible de charger les médicaments.")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MedicineListUiState.Loading
        )

    private fun toSuccessState(medicines: List<Medicine>): MedicineListUiState {
        return MedicineListUiState.Success(medicines.map { toItem(it) })
    }

    private fun toItem(medicine: Medicine): MedicineItem {
        val status = computeAvailabilityStatus(medicine)
        return MedicineItem(
            id = medicine.id,
            name = medicine.name,
            details = "${medicine.dosage} · ${medicine.form}",
            price = formatPrice(medicine.priceMillimes),
            statusLabel = statusLabel(status),
            statusTone = statusTone(status)
        )
    }

    private fun formatPrice(millimes: Long): String {
        val dinars = millimes / 1000
        val remainingMillimes = (millimes % 1000).toString().padStart(3, '0')
        return "$dinars,$remainingMillimes TND"
    }

    private fun statusLabel(status: AvailabilityStatus): String {
        return when (status) {
            AvailabilityStatus.Available -> "Disponible"
            AvailabilityStatus.Low -> "Stock faible"
            AvailabilityStatus.Unavailable -> "Indisponible"
            AvailabilityStatus.Orderable -> "Sur commande"
            AvailabilityStatus.FirmOrder -> "Commande ferme (PCT)"
        }
    }

    private fun statusTone(status: AvailabilityStatus): StatusTone {
        return when (status) {
            AvailabilityStatus.Available -> StatusTone.Positive
            AvailabilityStatus.Unavailable -> StatusTone.Negative
            AvailabilityStatus.Low,
            AvailabilityStatus.Orderable,
            AvailabilityStatus.FirmOrder -> StatusTone.Neutral
        }
    }
}