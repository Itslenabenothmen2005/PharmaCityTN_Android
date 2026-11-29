package com.example.pharmacitytn.data.mapper

import com.example.pharmacitytn.data.remote.dto.MedicineDto
import com.example.pharmacitytn.domain.model.Medicine
import com.example.pharmacitytn.domain.model.SupplyMode

fun MedicineDto.toDomain(): Medicine {
    return Medicine(
        id = id,
        pharmacyId = pharmacyId,
        name = name,
        dci = dci,
        dosage = dosage,
        form = form,
        priceMillimes = priceMillimes,
        quantity = quantity.toInt(),
        prescriptionRequired = prescriptionRequired,
        supplyMode = SupplyMode.entries.firstOrNull { it.name == supplyMode }
            ?: SupplyMode.Stock,
        lowStockThreshold = lowStockThreshold.toInt(),
        canBeOrdered = canBeOrdered,
        category = category,
        reference = reference,
        description = description
    )
}

fun Medicine.toDto(): MedicineDto {
    return MedicineDto(
        id = id,
        pharmacyId = pharmacyId,
        name = name,
        dci = dci,
        dosage = dosage,
        form = form,
        priceMillimes = priceMillimes,
        quantity = quantity.toLong(),
        prescriptionRequired = prescriptionRequired,
        supplyMode = supplyMode.name,
        lowStockThreshold = lowStockThreshold.toLong(),
        canBeOrdered = canBeOrdered,
        category = category,
        reference = reference,
        description = description
    )
}