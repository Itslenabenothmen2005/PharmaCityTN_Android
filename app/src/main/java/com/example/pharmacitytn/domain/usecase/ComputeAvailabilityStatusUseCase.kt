package com.example.pharmacitytn.domain.usecase

import com.example.pharmacitytn.domain.model.AvailabilityStatus
import com.example.pharmacitytn.domain.model.Medicine
import com.example.pharmacitytn.domain.model.SupplyMode
import javax.inject.Inject
class ComputeAvailabilityStatusUseCase @Inject constructor() {

    operator fun invoke(medicine: Medicine): AvailabilityStatus {
        return when (medicine.supplyMode) {
            SupplyMode.PctFirmOrder -> AvailabilityStatus.FirmOrder
            SupplyMode.Stock -> stockStatus(medicine)
            SupplyMode.PharmacyOrder -> when {
                medicine.quantity > 0 -> stockStatus(medicine)
                medicine.canBeOrdered -> AvailabilityStatus.Orderable
                else -> AvailabilityStatus.Unavailable
            }
        }
    }

    private fun stockStatus(medicine: Medicine): AvailabilityStatus {
        return when {
            medicine.quantity <= 0 -> AvailabilityStatus.Unavailable
            medicine.quantity <= medicine.lowStockThreshold -> AvailabilityStatus.Low
            else -> AvailabilityStatus.Available
        }
    }
}