package com.hadiradan.marjet.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hadiradan.marjet.presentation.screens.add_person.AddPersonScreen
import com.hadiradan.marjet.presentation.screens.formdetail.FormDetailScreen
import com.hadiradan.marjet.presentation.screens.formlist.FormListScreen
import com.hadiradan.marjet.presentation.screens.invoice.InvoiceRoute
import com.hadiradan.marjet.presentation.screens.home.HomeScreen
import com.hadiradan.marjet.presentation.screens.new_invoice.NewInvoiceScreen
import com.hadiradan.marjet.presentation.screens.new_invoice.QrScannerScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
//        startDestination = NavRoutes.HOME
        startDestination = NavRoutes.NEW_INVOICE
    ) {

        composable("qr_scanner") {
            QrScannerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = NavRoutes.HOME) {
            HomeScreen()
        }

        composable(route = NavRoutes.NEW_INVOICE) {
            NewInvoiceScreen(/*navController*/)
        }

        composable(route = NavRoutes.INVOICE) {
            InvoiceRoute(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Form List
        composable(route = NavRoutes.FORM_LIST) {
            FormListScreen(
                onFormClick = { formId ->
                    navController.navigate(NavRoutes.formDetailRoute(formId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Form Detail
        composable(
            route = NavRoutes.FORM_DETAIL,
            arguments = listOf(
                navArgument("formId") { type = NavType.IntType }
            )
        ) {
            FormDetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(route = NavRoutes.ADD_PERSON) {
            AddPersonScreen()
        }

    }
}
