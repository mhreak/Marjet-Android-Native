package com.hadiradan.marjet.presentation.mappers

import com.hadiradan.marjet.domain.model.product.Product
import com.hadiradan.marjet.presentation.models.InventoryUiModel
import com.hadiradan.marjet.presentation.models.ProductUiModel
import com.hadiradan.marjet.presentation.utils.extension.formatPrice


fun Product.toUiModel() = ProductUiModel(
    id = id,
    name = name,
    sku = sku,
    price = price,
    inventory = InventoryUiModel(
        value = inventory,
        unit = measurementUnit
    ),
    imageUrl = imageUrl,
    productType = productType,
)