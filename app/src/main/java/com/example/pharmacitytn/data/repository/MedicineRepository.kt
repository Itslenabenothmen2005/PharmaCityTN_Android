package com.example.pharmacitytn.data.repository

import com.example.pharmacitytn.domain.model.Medicine
import kotlinx.coroutines.flow.Flow

interface MedicineRepository {
    fun observeMedicines(pharmacyId: String): Flow<List<Medicine>>
}