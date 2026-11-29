package com.example.pharmacitytn.data.repository

import com.example.pharmacitytn.domain.model.Medicine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class MedicineRepositoryImpl : MedicineRepository {

    // Provisoire : renvoie une liste vide. Remplacé par Room
    // et Firestore  quand ces sources existeront.
    override fun observeMedicines(pharmacyId: String): Flow<List<Medicine>> {
        return flowOf(emptyList())
    }
}