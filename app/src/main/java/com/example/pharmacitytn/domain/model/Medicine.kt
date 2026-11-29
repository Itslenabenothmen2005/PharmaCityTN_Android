package com.example.pharmacitytn.domain.model

data class Medicine(
    val id: String,
    val pharmacyId: String,
    val name: String,
    val dci: String,
    val dosage: String,
    val form: String,
    val priceMillimes: Long,
    val quantity: Int,
    val prescriptionRequired: Boolean,
    val supplyMode: SupplyMode,
    val canBeOrdered: Boolean = false,
    val lowStockThreshold: Int = 5,
    val category: String = "",
    val reference: String = "",
    val description: String = ""
)