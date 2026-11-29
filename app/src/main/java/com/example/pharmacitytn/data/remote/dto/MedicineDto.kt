package com.example.pharmacitytn.data.remote.dto

data class MedicineDto(
    val id: String = "",
    val pharmacyId: String = "",
    val name: String = "",
    val dci: String = "",
    val dosage: String = "",
    val form: String = "",
    val priceMillimes: Long = 0L,
    val quantity: Long = 0L,
    val prescriptionRequired: Boolean = false,
    val supplyMode: String = "Stock",
    val canBeOrdered: Boolean = false,
    val lowStockThreshold: Long = 5L,
    val category: String = "",
    val reference: String = "",
    val description: String = ""
)