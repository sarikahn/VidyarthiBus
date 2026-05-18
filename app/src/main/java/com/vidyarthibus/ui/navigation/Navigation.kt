package com.vidyarthibus.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vidyarthibus.ui.screens.HomeScreen
import com.vidyarthibus.ui.screens.CrowdMeterScreen
import com.vidyarthibus.ui.screens.ReportScreen
import com.vidyarthibus.ui.screens.SharedAutoScreen
import com.vidyarthibus.ui.screens.AboutScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object CrowdMeter : Screen("crowd_meter/{routeId}") {
        fun createRoute(routeId: String) = "crowd_meter/$routeId"
    }
    object Report : Screen("report/{routeId}") {
        fun createRoute(routeId: String) = "report/$routeId"
    }
    object SharedAuto : Screen("shared_auto")
    object About : Screen("about")
}

@Composable
fun VidyarthiBusNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onRouteSelected = { routeId ->
                    navController.navigate(Screen.CrowdMeter.createRoute(routeId))
                },
                onSharedAutoClick = {
                    navController.navigate(Screen.SharedAuto.route)
                }
            )
        }
        composable(
            route = Screen.CrowdMeter.route,
            arguments = listOf(navArgument("routeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId") ?: return@composable
            CrowdMeterScreen(
                routeId = routeId,
                onReportClick = { navController.navigate(Screen.Report.createRoute(routeId)) },
                onSharedAuto = { navController.navigate(Screen.SharedAuto.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.Report.route,
            arguments = listOf(navArgument("routeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId") ?: return@composable
            ReportScreen(
                routeId = routeId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.SharedAuto.route) {
            SharedAutoScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}
