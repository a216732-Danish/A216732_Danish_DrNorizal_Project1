package com.example.a216732_danish_drnorizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a216732_danish_drnorizal_project1.ui.theme.A216732_Danish_DrNorizal_Project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { A216732_Danish_DrNorizal_Project1Theme { AppNavigation() } }
    }
}

// NAVIGATION: five screens, five routes
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // One ViewModel shared by all five screens
    val vm: FoodViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {

        // Screen 1: Home Menu
        composable("home") {
            HomeScreen(
                vm = vm,
                onAdd = { navController.navigate("add") },
                onCheck = { navController.navigate("check") },
                onList = { navController.navigate("list") },
                onOpen = { id -> navController.navigate("detail/$id") }
            )
        }

        // Screen 2: Form Input
        composable("add") {
            AddFoodScreen(
                vm = vm,
                onBack = { navController.popBackStack() },
                // after saving, show the new item on the list screen
                onSaved = { navController.navigate("list") { popUpTo("home") } }
            )
        }

        // Screen 3: Calculation / Processing
        composable("check") {
            ExpiryCheckScreen(
                vm = vm,
                onBack = { navController.popBackStack() },
                onOpen = { id -> navController.navigate("detail/$id") }
            )
        }

        // Screen 4: Summary List
        composable("list") {
            FoodListScreen(
                vm = vm,
                onBack = { navController.popBackStack() },
                onAdd = { navController.navigate("add") },
                onOpen = { id -> navController.navigate("detail/$id") }
            )
        }

        // Screen 5: Item Detail
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            FoodDetailScreen(
                vm = vm,
                id = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}