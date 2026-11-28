// Aaron Balayo - 101575606
// COMP3074 - Web Service Lab 1

package com.ricosuave141.webservicecontacts

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ricosuave141.webservicecontacts.ui.ContactDetailsScreen
import com.ricosuave141.webservicecontacts.ui.ContactListScreen

@Composable
fun ContactApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "contacts"
    ) {
        composable("contacts") {
            ContactListScreen(
                onContactClick = { userId ->
                    navController.navigate("details/$userId")
                }
            )
        }

        composable(route = "details/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments
                ?.getString("userId")
                ?.toIntOrNull()

            ContactDetailsScreen(
                userId = userId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
