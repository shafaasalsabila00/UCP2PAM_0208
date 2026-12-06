package com.example.ternakku.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.data.remote.RetrofitClient
import com.example.ternakku.data.repository.AuthRepository
import com.example.ternakku.ui.screen.DetailScreen
import com.example.ternakku.ui.screen.EditScreen
import com.example.ternakku.ui.screen.HomeScreen
import com.example.ternakku.ui.screen.TambahScreen
import com.example.ternakku.ui.screen.login.LoginScreen
import com.example.ternakku.ui.viewmodel.LoginViewModel
import com.example.ternakku.ui.viewmodel.LoginViewModelFactory

@Composable
fun AppNavHost(navController: NavHostController, sessionManager: SessionManager) {
    val start = if (sessionManager.getToken() != null) Routes.HOME else Routes.LOGIN

    NavHost(navController = navController, startDestination = start) {
        composable(Routes.LOGIN) {
            val authRepository = remember { AuthRepository(RetrofitClient.create(sessionManager)) }
            val loginViewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(authRepository)
            )
            LoginScreen(
                viewModel = loginViewModel,
                sessionManager = sessionManager,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onAdd = { navController.navigate(Routes.TAMBAH) },
                onItemClick = { navController.navigate(Routes.detail(it)) },
                onLogout = {
                    sessionManager.clear()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.TAMBAH) {
            TambahScreen(onBack = { navController.popBackStack() })
        }
        composable(
            Routes.DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: 0
            DetailScreen(
                id = id,
                onEdit = { navController.navigate(Routes.edit(id = it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            Routes.EDIT,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: 0
            EditScreen(
                id = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
