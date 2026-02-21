package org.delcom.pam_p3_ifs23048.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_2026_p3_ifs23048_olahraga.helper.ConstHelper
import org.delcom.pam_p3_ifs23048.ui.screens.HomeScreen
import org.delcom.pam_p3_ifs23048.ui.screens.ProfileScreen
import org.delcom.pam_p3_ifs23048.ui.screens.SportScreen
import org.delcom.pam_p3_ifs23048.ui.screens.SportDetailScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))
        ) {

            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path
            ) {
                HomeScreen(navController = navController)
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path
            ) {
                ProfileScreen(navController = navController)
            }

            // Sports List
            composable(
                route = ConstHelper.RouteNames.Sports.path
            ) {
                SportScreen(navController = navController)
            }

            // Sport Detail
            composable(
                route = ConstHelper.RouteNames.SportDetail.path,
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->

                val id = backStackEntry.arguments?.getInt("id") ?: 0

                SportDetailScreen(
                    navController = navController,
                    id = id
                )
            }
        }
    }
}