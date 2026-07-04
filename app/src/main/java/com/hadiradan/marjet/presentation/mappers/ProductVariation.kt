package com.hadiradan.marjet.presentation.mappers

import com.hadiradan.marjet.domain.model.product.ProductVariation
import com.hadiradan.marjet.presentation.models.InventoryUiModel
import com.hadiradan.marjet.presentation.models.ProductVariationUiModel
import com.hadiradan.marjet.presentation.utils.extension.formatPrice


fun ProductVariation.toUiModel() = ProductVariationUiModel(
    id = id,
    name = name,
    sku = sku,
    price = price,
    inventory = InventoryUiModel(
        value = inventory,
        unit = measurementUnit
    )
)

