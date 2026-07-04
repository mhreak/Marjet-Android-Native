import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

// ---------------------------------------------------------------------------
// 1. Abstract definition — هر زبان باید اینا رو پیاده‌سازی کنه
// ---------------------------------------------------------------------------

abstract class AppStrings {

    // region App
    abstract val appName: String
    // endregion

    // region Common
    abstract val name: String
    abstract val family: String
    abstract val idCode: String
    abstract val phoneNumber: String
    abstract val job: String
    abstract val province: String
    abstract val city: String
    abstract val addres: String
    abstract val personAddress: String
    // endregion

    // region Navigation / Actions
    abstract val nextStep: String
    abstract val submitForm: String
    abstract val retry: String
    abstract val cancel: String
    abstract val confirm: String
    abstract val close: String
    abstract val call: String
    abstract val copySKU: String
    // endregion

    // Add Person
    abstract val addNewPerson: String

    // endregion


    // region Success / Status
    abstract val submitSuccessMessage: String
    abstract val outOfStock: String
    abstract val emptyList: String
    abstract val unlimited: String
    // endregion

    // region Forms
    abstract val form: String
    abstract val forms: String
    abstract val otherForms: String
    // endregion

    // region Invoices
    abstract val invoices: String
    abstract val searchInInvoices: String
    abstract val invoice: String
    abstract val totalPrice: String
    abstract val details: String
    abstract val buyer: String
    abstract val seller: String
    // endregion

    // region Invoices
    abstract val productSKU: String
    abstract val allocatableInventory: String
    abstract val suppliedByFactory: String
    abstract val isManualCalculation: String
    abstract val calculate: String
    abstract val addProduct: String
    abstract val quantityRequiredError: String
    abstract val requestedQuantityLabel: String
    abstract val draft: String
    abstract val addInvoice: String
    abstract val noProductAddedToInvoice: String
    abstract val addProductHint: String
    // endregion

    // region Errors
    abstract val errorLoadingData: String
    abstract val errorFetchData: String
    abstract val errorLoadingList: String
    abstract val errorLoadingContent: String
    // endregion

    // region Selection
    abstract val selectPerson: String
    abstract val selectProduct: String
    abstract val addProductToOrder: String
    abstract val selectCustomer: String
    abstract val selectTime: String
    abstract val selectFile: String
    abstract val selectDate: String
    // endregion

    // region Search / Input hints
    abstract val nameOrNumber: String
    abstract val nameOrProductCode: String
    // endregion

    // region Product / Inventory
    abstract val code: String
    abstract val quantity: String
    abstract val pricePerUnit: String
    abstract val price: String
    abstract val inventory: String
    abstract val seeDetails: String
    abstract val minValue: String
    abstract val maxValue: String
    abstract val totalAmount: String
    // endregion

    // region Date / Time
    abstract val date: String
    abstract val fromDate: String
    abstract val toDate: String
    // endregion

    // region Location
    abstract val confirmLocation: String
    abstract val locationEmpty: String
    abstract val tapToChangeLocation: String
    abstract val location: String
    // endregion

    // region Formatted strings
    abstract fun helperCharRange(min: String, max: String): String
    abstract fun helperNumberRange(min: String, max: String): String
    abstract fun helperFileSize(maxMb: String): String
    abstract fun priceWithCurrency(amount: String): String
    abstract fun inventoryWithUnit(amount: String, unit: String): String
    abstract fun inventoryNoUnit(amount: String): String
    // endregion
}

// ---------------------------------------------------------------------------
// 2. فارسی
// ---------------------------------------------------------------------------

object FaStrings : AppStrings() {

    override val appName                = "مارجت"

    override val nextStep               = "بعدی"
    override val submitForm             = "ذخیره اطلاعات"
    override val retry                  = "تلاش مجدد"
    override val cancel                 = "انصراف"
    override val confirm                = "تأیید"
    override val close                  = "بستن"
    override val call                   = "تماس"
    override val copySKU                = "کد محصول کپی شد"


    override val addNewPerson           = "ثبت مشتری جدید"

    override val submitSuccessMessage   = "اطلاعات با موفقیت ثبت شد"
    override val outOfStock             = "ناموجود"
    override val emptyList              = "نتیجه‌ای یافت نشد"
    override val unlimited              = "نامحدود"

    override val form                   = "فرم"
    override val forms                  = "فرم‌ها"
    override val otherForms             = "سایر فرم‌ها"

    override val invoices               = "فاکتور ها"
    override val searchInInvoices       = "جستجو در فاکتور ها ..."
    override val invoice                = "فاکتور"
    override val totalPrice             = "مبلغ کل"
    override val details                = "توضیحات"
    override val buyer                  = "خریدار"
    override val seller                 = "فروشنده"


    override val productSKU             = "کد محصول"
    override val allocatableInventory   = "موجودی قابل تعهد"
    override val suppliedByFactory      = "محصول از کارخانه تامین شود"
    override val isManualCalculation    = "محاسبه به صورت دستی انجام شود"
    override val calculate              = "محاسبه کن"
    override val addProduct             = "ثبت کالا"
    override val quantityRequiredError  = "لطفا مقدار را وارد کنید"
    override val requestedQuantityLabel = "مقدار درخواستی شما بیشتر از موجودی قابل تعهد است"
    override val draft                  = "پیش نویس"
    override val addInvoice             = "ثبت فاکتور"
    override val noProductAddedToInvoice= "محصولی به فاکتور اضافه نشده است"
    override val addProductHint         = "برای افزودن محصول، + را بزنید یا اسکن بارکد استفاده کنید"


    override val errorLoadingData       = "خطا در بارگذاری اطلاعات"
    override val errorFetchData         = "خطا در دریافت اطلاعات"
    override val errorLoadingList       = "خطا در بارگذاری لیست"
    override val errorLoadingContent    = "خطا در بارگذاری محتوا"

    override val selectPerson           = "انتخاب خریدار"
    override val selectProduct          = "انتخاب محصول"
    override val addProductToOrder      = "افزودن محصول به سفارش"
    override val selectCustomer         = "انتخاب مشتری"
    override val selectTime             = "انتخاب زمان"
    override val selectFile             = "انتخاب فایل"
    override val selectDate             = "انتخاب تاریخ"

    override val nameOrNumber           = "نام یا شماره موبایل"
    override val nameOrProductCode      = "نام یا کد محصول"

    override val code                   = "کد"
    override val quantity               = "مقدار"
    override val pricePerUnit           = "قیمت هر واحد"
    override val price                  = "قیمت"
    override val inventory              = "موجودی"
    override val seeDetails             = "جهت انتخاب مشخصات ضربه بزنید"
    override val minValue               = "کمترین"
    override val maxValue               = "بیشترین"
    override val totalAmount            = "قیمت کل"

    override val date                   = "تاریخ"
    override val fromDate               = "از تاریخ"
    override val toDate                 = "تا تاریخ"

    override val confirmLocation        = "تأیید موقعیت"
    override val locationEmpty          = "موقعیت انتخاب نشده"
    override val tapToChangeLocation    = "برای تغییر موقعیت روی نقشه بزنید"
    override val location               = "موقعیت مکانی"

    override fun helperCharRange(min: String, max: String)  = "تعداد کاراکتر مجاز: $min تا $max"
    override fun helperNumberRange(min: String, max: String) = "بازه عددی مجاز: $min تا $max"
    override fun helperFileSize(maxMb: String)               = "حداکثر حجم فایل: $maxMb مگابایت"
    override fun priceWithCurrency(amount: String)           = "$amount ریال"
    override fun inventoryWithUnit(amount: String, unit: String) = "$amount $unit"
    override fun inventoryNoUnit(amount: String)             = amount
}

// ---------------------------------------------------------------------------
// 3. انگلیسی
// ---------------------------------------------------------------------------

object EnStrings : AppStrings() {

    override val appName                = "Marjet"

    override val nextStep               = "Next"
    override val submitForm             = "Save Information"
    override val retry                  = "Retry"
    override val cancel                 = "Cancel"
    override val confirm                = "Confirm"
    override val close                  = "Close"
    override val call                   = "Call"
    override val copySKU                = "SKU Copied"


    override val addNewPerson           = "Add New Person"

    override val submitSuccessMessage   = "Information saved successfully"
    override val outOfStock             = "Out of Stock"
    override val emptyList              = "No results found"
    override val unlimited              = "Unlimited"

    override val form                   = "Form"
    override val forms                  = "Forms"
    override val otherForms             = "Other Forms"

    override val invoices               = "Invoices"
    override val searchInInvoices       = "Search in invoices..."
    override val invoice                = "Invoice"
    override val totalPrice             = "Total Price"
    override val details                = "Details"
    override val buyer                  = "Buyer"
    override val seller                 = "Seller"

    override val productSKU             = "SKU"
    override val allocatableInventory   = "Allocatable Inventory"
    override val suppliedByFactory      = "Supplied By Factory"
    override val isManualCalculation    = "Is Manual Calculation"
    override val calculate              = "Calculate"
    override val addProduct             = "Add Product"
    override val quantityRequiredError  = "Quantity Required Error"
    override val requestedQuantityLabel = "Request Quantity Label"
    override val draft                  = "Draft"
    override val addInvoice             = "Add Invoice"
    override val noProductAddedToInvoice= "No Product Added To Invoice"
    override val addProductHint         = "Add Product Hint"

    override val errorLoadingData       = "Error loading data"
    override val errorFetchData         = "Error fetching data"
    override val errorLoadingList       = "Error loading list"
    override val errorLoadingContent    = "Error loading content"

    override val selectPerson           = "Select Buyer"
    override val selectProduct          = "Select Product"
    override val addProductToOrder      = "Add Product To Order"
    override val selectCustomer         = "Select Customer"
    override val selectTime             = "Select Time"
    override val selectFile             = "Select File"
    override val selectDate             = "Select Date"

    override val nameOrNumber           = "Name or mobile number"
    override val nameOrProductCode      = "Name or product code"

    override val code                   = "Code"
    override val quantity               = "Quantity"
    override val pricePerUnit           = "Price Per Unit"
    override val price                  = "Price"
    override val inventory              = "Inventory"
    override val seeDetails             = "Tap to select specifications"
    override val minValue               = "Minimum"
    override val maxValue               = "Maximum"
    override val totalAmount            = "Total Price"


    override val date                   = "Date"
    override val fromDate               = "From date"
    override val toDate                 = "To date"

    override val confirmLocation        = "Confirm Location"
    override val locationEmpty          = "No location selected"
    override val tapToChangeLocation    = "Tap on map to change location"
    override val location               = "Location"

    override fun helperCharRange(min: String, max: String)  = "Allowed characters: $min to $max"
    override fun helperNumberRange(min: String, max: String) = "Allowed range: $min to $max"
    override fun helperFileSize(maxMb: String)               = "Max file size: $maxMb MB"
    override fun priceWithCurrency(amount: String)           = "$amount IRR"
    override fun inventoryWithUnit(amount: String, unit: String) = "$amount $unit"
    override fun inventoryNoUnit(amount: String)             = amount
}

// ---------------------------------------------------------------------------
// 4. LocalizationManager — تغییر زبان در runtime
// ---------------------------------------------------------------------------

object LocalizationManager {
    var currentStrings: AppStrings by mutableStateOf(FaStrings)
        private set

    fun setLanguage(lang: Language) {
        currentStrings = when (lang) {
            Language.FA -> FaStrings
            Language.EN -> EnStrings
        }
    }

    /** تشخیص خودکار زبان دستگاه */
    fun applyDeviceLocale() {
        val lang = Locale.getDefault().language
        setLanguage(if (lang == "fa") Language.FA else Language.EN)
    }
}

enum class Language { FA, EN }

// ---------------------------------------------------------------------------
// 5. CompositionLocal — دسترسی راحت در هر Composable
// ---------------------------------------------------------------------------

val LocalStrings = compositionLocalOf<AppStrings> { FaStrings }

@Composable
fun ProvideStrings(
    strings: AppStrings = LocalizationManager.currentStrings,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalStrings provides strings) {
        content()
    }
}