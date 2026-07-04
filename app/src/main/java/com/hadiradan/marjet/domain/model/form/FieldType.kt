package com.hadiradan.marjet.domain.model.form

enum class FieldType(val id: Int) {
    SINGLE_LINE_TEXT(1),
    MULTI_LINE_TEXT(2),
    NUMBER(3),
    PHONE(4),
    EMAIL(5),
    LINK(6),
    DATE(7),
    FILE(8),
    SELECTABLE(9),
    LOCATION(10),
    CUSTOMER_SELECT(11),
    PRODUCT_SELECT(12),
    TIME_PICKER(13);

    companion object {
        fun fromId(id: Int): FieldType =
            entries.firstOrNull { it.id == id } ?: SINGLE_LINE_TEXT
    }
}