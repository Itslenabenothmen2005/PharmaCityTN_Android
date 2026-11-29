package com.example.pharmacitytn.data.mapper

import com.example.pharmacitytn.data.local.entity.MedicineEntity
import com.example.pharmacitytn.domain.model.Medicine

fun MedicineEntity.toDomain(): Medicine {
    return Medicine(
        id = id,
        pharmacyId = pharmacyId,
        name = name,
        dci = dci,
        dosage = dosage,
        form = form,
        priceMillimes = priceMillimes,
        quantity = quantity,
        prescriptionRequired = prescriptionRequired,
        supplyMode = supplyMode.toSupplyMode(),
        canBeOrdered = canBeOrdered,
        lowStockThreshold = lowStockThreshold,
        category = category,
        reference = reference,
        description = description
    )
}

fun Medicine.toEntity(): MedicineEntity {
    return MedicineEntity(
        id = id,
        pharmacyId = pharmacyId,
        name = name,
        dci = dci,
        dosage = dosage,
        form = form,
        priceMillimes = priceMillimes,
        quantity = quantity,
        prescriptionRequired = prescriptionRequired,
        supplyMode = supplyMode.name,
        canBeOrdered = canBeOrdered,
        lowStockThreshold = lowStockThreshold,
        category = category,
        reference = reference,
        description = description
    )
}