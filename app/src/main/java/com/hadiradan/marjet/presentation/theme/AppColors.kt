package com.hadiradan.marjet.presentation.theme

import androidx.compose.ui.graphics.Color

data class AppColors(
    // ── Backgrounds ──────────────────────────────
    val background: Color,
    val backgroundGradientStart: Color,
    val backgroundGradientEnd: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val surface: Color,
    val scrim: Color,
    val surfaceVariant: Color,
    val surfaceContainer: Color,
    val secondaryBackground: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,


    // ── Primary & Brand ──────────────────────────
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val tertiary: Color,

    // ── Text ─────────────────────────────────────
    val onBackground: Color,
    val onSurface: Color,
    val onSurfaceVariant: Color,
    val invoiceDetailsTitle: Color,

    // ── Icons ────────────────────────────────────
    val invoiceDetailsIcons: Color,

    // ── Price / Highlight ────────────────────────
    val priceColor: Color,

    // ── Invoice Header Gradients ─────────────────
    val headerInvoiceGradientStart: Color,
    val headerInvoiceGradientEnd: Color,
    val headerPersonGradientStart: Color,
    val headerPersonGradientEnd: Color,

    // ── Invoice Status Card      ─────────────────

    val statusCards : Color,

    // ── Divider & Outline ────────────────────────
    val dividerColor: Color,
    val outline: Color,
    val outlineVariant: Color,


    // ── Status ───────────────────────────────────
    val error: Color,
    val onError: Color,
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,

    // ── Search Bar ───────────────────────────────
    val searchBarButton: Color,
    val searchBarButtonLight: Color,
    val searchBarButtonVeryLight: Color,

    // ── isDark flag ──────────────────────────────
    val isDark: Boolean
)