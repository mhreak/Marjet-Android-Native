package com.hadiradan.marjet.presentation.utils.extension

fun Long.formatPrice(): String {
    return String.format("%,d ریال", this)
}

fun Double.formatInventory(): String {
    return if (this == this.toLong().toDouble()) {
        this.toLong().toString()
    } else {
        String.format("%.2f", this)
    }
}