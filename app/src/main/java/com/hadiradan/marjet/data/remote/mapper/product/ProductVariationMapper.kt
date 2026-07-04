package com.hadiradan.marjet.data.remote.mapper.product

import com.hadiradan.marjet.data.remote.dto.product.ProductVariationDto
import com.hadiradan.marjet.domain.model.product.ProductVariation

fun ProductVariationDto.toDomain() = ProductVariation(
    id = productVariationId,
    name = productVariationName,
    sku = sku,
    price = price,
    inventory = inventory,
    productId = productId,
    measurementUnit = measurementUnit
)