package com.example.pharmacitytn.domain.usecase

import com.example.pharmacitytn.data.repository.MedicineRepository
import com.example.pharmacitytn.domain.model.Medicine
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetMedicinesUseCase @Inject constructor(
    private val repository: MedicineRepository
) {

    operator fun invoke(pharmacyId: String): Flow<List<Medicine>> {
        return repository.observeMedicines(pharmacyId)
    }
}