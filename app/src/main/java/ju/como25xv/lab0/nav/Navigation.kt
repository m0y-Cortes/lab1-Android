package ju.como25xv.lab0.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ju.como25xv.lab0.data.TodoViewModel
import ju.como25xv.lab0.screen.*

@Composable
fun TodoNavHost(
    navController: NavHostController,
    viewModel: TodoViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToCreate = { navController.navigate("create") },
                onNavigateToView = { todoId ->
                    navController.navigate("view/$todoId")
                }
            )
        }

        composable("create") {
            CreateScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "view/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: return@composable
            ViewScreen(
                todoId = todoId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToUpdate = { id ->
                    navController.navigate("update/$id")
                }
            )
        }

        composable(
            route = "update/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: return@composable
            UpdateScreen(
                todoId = todoId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}