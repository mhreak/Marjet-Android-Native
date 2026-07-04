package com.hadiradan.marjet.presentation.navigation

object NavRoutes {
    const val HOME = "home"
    const val INVOICE = "invoice"
    const val DETAIL = "detail/{postId}"
    const val NEW_INVOICE = "new_invoice"

    // Form routes
    const val FORM_LIST = "form_list"
    const val FORM_DETAIL = "form_detail/{formId}"
    const val ADD_PERSON = "add_person"



    fun detailRoute(postId: Int) = "detail/$postId"
    fun formDetailRoute(formId: Int) = "form_detail/$formId"



}