package com.example.pharmacitytn.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pharmacitytn.data.local.dao.MedicineDao
import com.example.pharmacitytn.data.local.entity.MedicineEntity

@Database(
    entities = [MedicineEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun medicineDao(): MedicineDao
}