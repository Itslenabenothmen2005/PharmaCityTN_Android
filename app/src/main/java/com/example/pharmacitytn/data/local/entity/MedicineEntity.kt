package com.example.pharmacitytn.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "medicines",
    indices = [Index(value = ["pharmacyId"])]
)
data class MedicineEntity(
    @PrimaryKey val id: String,
    val pharmacyId: String,
    val name: String,
    val dci: String,
    val dosage: String,
    val form: String,
    val priceMillimes: Long,
    val quantity: Int,
    val prescriptionRequired: Boolean,
    val supplyMode: String,
    val canBeOrdered: Boolean,
    val lowStockThreshold: Int,
    val category: String,
    val reference: String,
    val description: String
)