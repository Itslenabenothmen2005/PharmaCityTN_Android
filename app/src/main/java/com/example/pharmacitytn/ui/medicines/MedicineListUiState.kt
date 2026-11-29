package com.example.pharmacitytn.ui.medicines

import com.example.pharmacitytn.ui.components.StatusTone

data class MedicineItem(
    val id: String,
    val name: String,
    val details: String,
    val price: String,
    val statusLabel: String,
    val statusTone: StatusTone
)

sealed interface MedicineListUiState {
    data object Loading : MedicineListUiState
    data class Success(val items: List<MedicineItem>) : MedicineListUiState
    data class Error(val message: String) : MedicineListUiState
}