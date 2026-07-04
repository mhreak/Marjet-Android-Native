package com.hadiradan.marjet.presentation.theme

import androidx.compose.ui.graphics.Color
import com.hadiradan.marjet.presentation.theme.AppColors

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF625b71)
val SearchBarButtons = Color(0xFF1c3f64)
val SearchBarButtonsLight = Color(0xFF224b7a)
val SearchBarButtonsVeryLight = Color(0xFF2a4e68)
val InvoiceDetailsIcons = Color(0xFF4a92a9)
val InvoiceDetailsTitle = Color(0xFFB3B7BF)
val ErrorColor = Color(0xFFE74C3C)
val OnErrorColor = Color(0xFFFFFFFF)
val SuccessColor = Color(0xFF278C48)
val OnSuccessColor = Color(0xFFFFFFFF)
val PriceColor = Color(0xFF16C64F)

val Yellow =Color(0xFFefe348)
val Orange = Color(0xFFFF6B35)
val Gold = Color(0xFFFFB347)
val Green = Color(0xFF48C774)
val Blue = Color(0xFF2757ED)
val Cyan =Color(0xFF4A92A9)
val Purple = Color(0xFF9D4EDD)
val Red = Color(0xFFE74C3C)
val Gray = Color(0xFFD4D4D4)
val Charcoal  = Color(0xFF20262D)

val Magenta = Color(0xFFFF006E)    // صورتی-ارغوانی خیلی شارپ
val Lime = Color(0xFFCCFF00)      // لیمویی فسفری
val Teal = Color(0xFF06D6A0)      // فیروزه‌ای روشن
val Indigo = Color(0xFF5B21B6)    // نیلی تیره و شارپ
val Coral = Color(0xFFFF5A5F)     // مرجانی شارپ
val Violet = Color(0xFFB24BF3)    // بنفش روشن‌تر





val PrimaryColor = Color(0xFFefe348)
val SecondaryColor = Color(0xFF2757ed)
val TertiaryColor = Color(0xFF4a92a9)
val Scrim = Color(0xFF000000)

val BackgroundStart = Color(0xFF101724)
val BackgroundEnd = Color(0xFF1E2A3F)
val PrimaryContainer = Color(0xFFADBBCB)
val SecondaryBackGround = Color(0xFFcdd2de)
val SecondaryContainer = Color(0xFFD6D6D7)

val LerrorContainer = Color(0xFFF9DEDC)
val LonErrorContainer = Color(0xFF410E0B)
val DerrorContainer = Color(0xFF8C1D18)
val DonErrorContainer = Color(0xFFF9DEDC)
val DonPrimaryContainer = Color(0xFFF9DEDC)
val LonPrimaryContainer = Color(0xFFF9DEDC)
val LSecondaryContainer = Color(0xFFDCE4FF)
val LOnSecondaryContainer = Color(0xFF001A43)

val LTertiaryContainer = Color(0xFFD5EEF5)
val LOnTertiaryContainer = Color(0xFF001F26)
val DSecondaryContainer = Color(0xFF2343A5)
val DOnSecondaryContainer = Color(0xFFDCE4FF)

val DTertiaryContainer = Color(0xFF275E6D)
val DOnTertiaryContainer = Color(0xFFD5EEF5)

// رنگ‌های بک‌گراند
//val Background       = Color() // بک‌گراند اصلی
//val Surface          = Color(0xFF262c3c) // سطح کارت‌ها و کامپوننت‌ها
//val Surface          = Color(0xFF2e3540) // سطح کارت‌ها و کامپوننت‌ها
val Surface          = Color(0xFFcdd2de) // سطح کارت‌ها و کامپوننت‌ها
//val SurfaceVariant   = Color() // تنوع سطح

// رنگ‌های متن = Color()
//val OnPrimary        = Color() // متن روی Primary
//val OnSecondary      = Color() // متن روی Secondary
//val OnBackground     = Color() // متن روی Background
//val OnSurface        = Color() // متن روی Surface
// رنگ‌های وضعیت = Color()
val Error            = Color(0xFFFDFDFD) // خطا
val Success          = Color(0xFF278C48) // موفقیت
//val Warning          = Color() // هشدار
//val Info             = Color() // اطلاعات
//val Gray50           = Color() // خاکستری خیلی روشن
//val Gray100          = Color()
//val Gray200          = Color()
//val Gray900          = Color() // خاکستری خیلی تیره

//val Outline          = Color() // خطوط و بوردرها
//val Divider          = Color() // دیوایدرها
//val Disabled         = Color() // غیرفعال


// ════════════════════════════════════════════
//  App Color Instances
// ════════════════════════════════════════════

val DarkAppColors = AppColors(
    isDark = true,

    background = Color(0xFF101724),
    backgroundGradientStart = BackgroundStart,
    backgroundGradientEnd = BackgroundEnd,
    primaryContainer            = PrimaryContainer,
    surface = Color(0xFF1A1F2E),
    scrim = Scrim,
    surfaceVariant = Color(0xFF1E1E1E),
    surfaceContainer = Charcoal,
    secondaryBackground = Color(0xFF1C2333),
    onPrimaryContainer          = DonPrimaryContainer,


    secondaryContainer          = DSecondaryContainer,
    onSecondaryContainer        = DOnSecondaryContainer,
    tertiaryContainer           = DTertiaryContainer,
    onTertiaryContainer         = DOnTertiaryContainer,

    errorContainer              = DerrorContainer,
    onErrorContainer            = DonErrorContainer,


    primary = Color(0xFF66A3FF),
    onPrimary = Color.Black,
    secondary = SecondaryColor,
    tertiary = TertiaryColor,

    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = Color(0xFFBDC1C6),
    invoiceDetailsTitle = Color(0xFFE8EAED),

    invoiceDetailsIcons = Color(0xFFBDC1C6),
    priceColor = Color(0xFF8AB4F8),

    headerInvoiceGradientStart = Color(0xFF1A1F2E),
    headerInvoiceGradientEnd = Color(0xFF0A2F5C),
    headerPersonGradientStart = Color(0xFF2C3A4F),
    headerPersonGradientEnd = Color(0xFF3D4E68),

    statusCards                 = Charcoal,


    dividerColor = Color(0xFF3C4043),
    outline = Color(0xFF2B2D30),
    outlineVariant = Color(0xFF2B2D30),

    error                       = ErrorColor,
    onError                     = OnErrorColor,
    success                     = SuccessColor,
    onSuccess                   = OnSuccessColor,
    warning                     = Orange,
    onWarning                   = OnSuccessColor,

    searchBarButton = SearchBarButtons,
    searchBarButtonLight = SearchBarButtonsLight,
    searchBarButtonVeryLight = SearchBarButtonsVeryLight,
)

val LightAppColors = AppColors(
    isDark = false,

    background                  = Color(0xFFF5F5F5),
    backgroundGradientStart     = Color(0xFFE8EEF7),
    backgroundGradientEnd       = Color(0xFFD0D9EC),
    primaryContainer            = PrimaryContainer,
    scrim                       = Scrim,
    surface                     = Color(0xFFcdd2de),
    surfaceVariant              = Color(0xFFF0F0F0),
    surfaceContainer            = Charcoal,
    secondaryBackground         = SecondaryBackGround,
    errorContainer              = LerrorContainer,
    onErrorContainer            = LonErrorContainer,
    onPrimaryContainer          = LonPrimaryContainer,

    secondaryContainer          = LSecondaryContainer,
    onSecondaryContainer        = LOnSecondaryContainer,
    tertiaryContainer           = LTertiaryContainer,
    onTertiaryContainer         = LOnTertiaryContainer,

    primary                     = Color(0xFF0066CC),
    onPrimary                   = Color.White,
    secondary                   = SecondaryColor,
    tertiary                    = TertiaryColor,


    onBackground                = Color.Black,
    onSurface                   = Color(0xFF1D1C1C),
    onSurfaceVariant            = Color(0xFFFFFFFF),
//    onSurfaceVariant            = Color(0xFF5F6368),
    invoiceDetailsTitle         = Color(0xFF3C4043),

    invoiceDetailsIcons         = Color(0xFF5F6368),
    priceColor                  = Color(0xFF0D47A1),

    headerInvoiceGradientStart  = Color(0xFF262c3c),
    headerInvoiceGradientEnd    = Color(0xFF0D47A1),
    headerPersonGradientStart   = Color(0xFF101724),
    headerPersonGradientEnd     = Color(0xFF1E2A3F),


    statusCards                 = Charcoal,

    dividerColor                = Color(0xFFE0E0E0),
    outline                     = Color(0xFFCCCCCC),
    outlineVariant              = Color(0xFFB1B0B0),

    error                       = ErrorColor,
    onError                     = OnErrorColor,
    success                     = SuccessColor,
    onSuccess                   = OnSuccessColor,
    warning                     = Orange,
    onWarning                   = OnSuccessColor,

    searchBarButton             = SearchBarButtons,
    searchBarButtonLight        = SearchBarButtonsLight,
    searchBarButtonVeryLight    = SearchBarButtonsVeryLight,
)