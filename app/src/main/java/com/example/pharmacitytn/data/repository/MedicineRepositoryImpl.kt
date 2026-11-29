package com.example.pharmacitytn.data.repository

import com.example.pharmacitytn.data.local.dao.MedicineDao
import com.example.pharmacitytn.data.mapper.toDomain
import com.example.pharmacitytn.domain.model.Medicine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MedicineRepositoryImpl @Inject constructor(
    private val medicineDao: MedicineDao
) : MedicineRepository {

    override fun observeMedicines(pharmacyId: String): Flow<List<Medicine>> {
        return medicineDao.observeByPharmacy(pharmacyId)
            .map { entities -> entities.map { it.toDomain() } }
    }
}