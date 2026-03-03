package org.delcom.pam_p4_ifs23011.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs23011.helper.ConstHelper
import org.delcom.pam_p4_ifs23011.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs23011.ui.screens.HomeScreen
import org.delcom.pam_p4_ifs23011.ui.screens.BajuAddScreen
import org.delcom.pam_p4_ifs23011.ui.screens.BajuDetailScreen
import org.delcom.pam_p4_ifs23011.ui.screens.BajuEditScreen
import org.delcom.pam_p4_ifs23011.ui.screens.BajuScreen
import org.delcom.pam_p4_ifs23011.ui.screens.ProfileScreen
import org.delcom.pam_p4_ifs23011.ui.viewmodels.BajuViewModel
import org.delcom.pam_p4_ifs23011.ui.screens.PlantsScreen
import org.delcom.pam_p4_ifs23011.ui.viewmodels.PlantViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    bajuViewModel: BajuViewModel,
    plantViewModel: PlantViewModel
) {
    // Inisialisasi SnackbarHostState
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState){ snackbarData ->
            CustomSnackbar(snackbarData, onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() })
        } },
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(
                    navController = navController,
                )
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(
                    navController = navController,
                    bajuViewModel = bajuViewModel
                )
            }

            // Baju
            composable(
                route = ConstHelper.RouteNames.Baju.path,
            ) { _ ->
                BajuScreen(
                    navController = navController,
                    bajuViewModel = bajuViewModel
                )
            }

            composable(ConstHelper.RouteNames.Plants.path) {
                PlantsScreen(navController = navController, plantViewModel = plantViewModel) // Pastikan plantViewModel di-inject di MainActivity
            }

            // Baju Add
            composable(
                route = ConstHelper.RouteNames.BajuAdd.path,
            ) { _ ->
                BajuAddScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    bajuViewModel = bajuViewModel
                )
            }

            // Baju Detail
            composable(
                route = ConstHelper.RouteNames.BajuDetail.path,
                arguments = listOf(
                    navArgument("bajuId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val bajuId = backStackEntry.arguments?.getString("bajuId") ?: ""

                BajuDetailScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    bajuViewModel = bajuViewModel,
                    bajuId = bajuId
                )
            }

            // Baju Edit
            composable(
                route = ConstHelper.RouteNames.BajuEdit.path,
                arguments = listOf(
                    navArgument("bajuId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val bajuId = backStackEntry.arguments?.getString("bajuId") ?: ""

                BajuEditScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    bajuViewModel = bajuViewModel,
                    bajuId = bajuId
                )
            }
        }
    }

}