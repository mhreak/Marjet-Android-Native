package com.hadiradan.marjet.data.remote.mapper.product

import android.util.Log
import com.hadiradan.marjet.data.remote.dto.product.ProductDto
import com.hadiradan.marjet.domain.model.product.Product


fun ProductDto.toDomain(): Product {
    Log.d("MAPPER", "ProductType from DTO: $ProductType")
    return Product(
        id = ProductId,
        name = Name,
        sku = SKU,
        price = Price ?: 0L,
        inventory = Inventory,
        imageUrl = ImageFileName,
        measurementUnit =MeasurementUnit ,
        productType = ProductType ?: 1
    )
}
/*
fun ProductDto.toDomain() = Product(

    id = ProductId,
    name = Name,
    sku = SKU,
    price = Price ?: 0L,
    inventory = Inventory,
    imageUrl = ImageFileName,
    productType = ProductType ?: 1

)
*/
