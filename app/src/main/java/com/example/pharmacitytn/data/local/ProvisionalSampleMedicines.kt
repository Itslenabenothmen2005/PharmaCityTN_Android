package com.example.pharmacitytn.data.local

import com.example.pharmacitytn.data.local.entity.MedicineEntity

// PROVISOIRE : données fictives (noms, prix, stocks inventés), à supprimer
// quand le formulaire d'ajout du pharmacien existera.
internal val provisionalSampleMedicines: List<MedicineEntity> = listOf(
    MedicineEntity(
        id = "sample-1",
        pharmacyId = "pharmacy-1",
        name = "Paracétamol 500 mg",
        dci = "Paracétamol",
        dosage = "500 mg",
        form = "Comprimé",
        priceMillimes = 1200,
        quantity = 40,
        prescriptionRequired = false,
        supplyMode = "Stock",
        canBeOrdered = false,
        lowStockThreshold = 5,
        category = "Antalgique",
        reference = "REF-001",
        description = "Exemple fictif : stock suffisant."
    ),
    MedicineEntity(
        id = "sample-2",
        pharmacyId = "pharmacy-1",
        name = "Ibuprofène 400 mg",
        dci = "Ibuprofène",
        dosage = "400 mg",
        form = "Comprimé",
        priceMillimes = 2500,
        quantity = 3,
        prescriptionRequired = false,
        supplyMode = "Stock",
        canBeOrdered = false,
        lowStockThreshold = 5,
        category = "Anti-inflammatoire",
        reference = "REF-002",
        description = "Exemple fictif : stock faible."
    ),
    MedicineEntity(
        id = "sample-3",
        pharmacyId = "pharmacy-1",
        name = "Amoxicilline 1 g",
        dci = "Amoxicilline",
        dosage = "1 g",
        form = "Gélule",
        priceMillimes = 4750,
        quantity = 0,
        prescriptionRequired = true,
        supplyMode = "Stock",
        canBeOrdered = false,
        lowStockThreshold = 5,
        category = "Antibiotique",
        reference = "REF-003",
        description = "Exemple fictif : rupture de stock."
    ),
    MedicineEntity(
        id = "sample-4",
        pharmacyId = "pharmacy-1",
        name = "Vitamine D3",
        dci = "Cholécalciférol",
        dosage = "1000 UI",
        form = "Gouttes",
        priceMillimes = 9300,
        quantity = 0,
        prescriptionRequired = false,
        supplyMode = "PharmacyOrder",
        canBeOrdered = true,
        lowStockThreshold = 5,
        category = "Complément",
        reference = "REF-004",
        description = "Exemple fictif : sur commande à la pharmacie."
    ),
    MedicineEntity(
        id = "sample-5",
        pharmacyId = "pharmacy-1",
        name = "Médicament sous procédure PCT",
        dci = "Substance fictive",
        dosage = "10 mg",
        form = "Injection",
        priceMillimes = 120000,
        quantity = 0,
        prescriptionRequired = true,
        supplyMode = "PctFirmOrder",
        canBeOrdered = true,
        lowStockThreshold = 5,
        category = "Traitement spécialisé",
        reference = "REF-005",
        description = "Exemple fictif : commande ferme via la PCT."
    )
)