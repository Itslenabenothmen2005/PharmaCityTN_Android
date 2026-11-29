package com.example.pharmacitytn.data.mapper

import com.example.pharmacitytn.domain.model.SupplyMode

internal fun String.toSupplyMode(): SupplyMode {
    return SupplyMode.entries.firstOrNull { it.name == this } ?: SupplyMode.Stock
}
//Returns the first element matching the given predicate, or null if element was not found.