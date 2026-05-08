package com.simatra.eduvote.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.simatra.eduvote.ui.screens.*

sealed class Screen(val route: String) {
    object Landing   : Screen("landing")
    object Register  : Screen("register")
    object VoterLogin: Screen("voter_login")
    object Ballot    : Screen("ballot")
    object Results   : Screen("results")
    object AdminLogin: Screen("admin_login")
    object Admin     : Screen("admin")
}

@Composable
fun EduVoteNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Landing.route
    ) {
        composable(Screen.Landing.route) {
            LandingScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.VoterLogin.route) {
            VoterLoginScreen(navController)
        }
        composable(Screen.Ballot.route) {
            BallotScreen(navController)
        }
        composable(Screen.Results.route) {
            ResultsScreen(navController)
        }
        composable(Screen.AdminLogin.route) {
            AdminLoginScreen(navController)
        }
        composable(Screen.Admin.route) {
            AdminScreen(navController)
        }
    }
}
