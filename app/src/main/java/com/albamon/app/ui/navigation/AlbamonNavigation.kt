package com.albamon.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.albamon.app.ui.screens.main.MainScreen
import com.albamon.app.ui.screens.search.SearchScreen
import com.albamon.app.ui.screens.webview.WebViewScreen

@Composable
fun AlbamonNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "main",
        modifier = modifier
    ) {
        composable("main") {
            MainScreen(
                onNavigateToSearch = {
                    navController.navigate("search")
                },
                onNavigateToWebView = { url ->
                    navController.navigate("webview?url=$url")
                }
            )
        }
        
        composable("search") {
            SearchScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToWebView = { url ->
                    navController.navigate("webview?url=$url")
                }
            )
        }
        
        composable("webview?url={url}") { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: "https://m.albamon.com"
            WebViewScreen(
                url = url,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
