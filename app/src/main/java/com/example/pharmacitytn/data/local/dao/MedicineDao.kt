package com.example.pharmacitytn.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.pharmacitytn.data.local.entity.MedicineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {

    @Query("SELECT * FROM medicines WHERE pharmacyId = :pharmacyId ORDER BY name")
    fun observeByPharmacy(pharmacyId: String): Flow<List<MedicineEntity>>

    @Upsert
    suspend fun upsertAll(medicines: List<MedicineEntity>)
}