package com.hadiradan.marjet.presentation.utils.extension

import android.content.Context
import com.hadiradan.marjet.presentation.models.InventoryUiModel
import com.hadiradan.marjet.presentation.models.ProductUiModel
import com.hadiradan.marjet.presentation.models.ProductVariationUiModel


fun ProductUiModel.displayPrice(): String {
    val strings = LocalizationManager.currentStrings
    return if (price > 0) {
        strings.priceWithCurrency(price.formatPrice())
    } else {
        strings.outOfStock
    }
}
fun ProductVariationUiModel.displayPrice(): String {
    val strings = LocalizationManager.currentStrings
    return if (price > 0) {
        strings.priceWithCurrency(price.formatPrice())
    } else {
        strings.outOfStock
    }
}


fun InventoryUiModel.display(): String {
    val strings = LocalizationManager.currentStrings

    val amountText =
        if (value % 1 == 0.0)
            value.toInt().toString()
        else
            value.toString()

    return if (value > 0) {
        if (unit.isBlank()) {
            strings.inventoryNoUnit(amountText)
        } else {
            strings.inventoryWithUnit(amountText, unit)
        }
    } else {
        strings.outOfStock
    }
}


/*fun InventoryUiModel.display(): String {
    val strings = LocalizationManager.currentStrings
    return if (value > 0) {
        if (unit.isBlank()) {
            strings.inventoryNoUnit(value.toString())
        } else {
            strings.inventoryWithUnit(value.toString(), unit)
        }
    } else {
        strings.outOfStock
    }
}*/
