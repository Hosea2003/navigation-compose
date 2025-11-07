package com.rindra.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.rindra.navigation.screen.HomeRoute
import com.rindra.navigation.screen.HomeScreen
import com.rindra.navigation.screen.LoginRoute
import com.rindra.navigation.screen.LoginScreen
import com.rindra.navigation.screen.UserDetailsRoute
import com.rindra.navigation.screen.UserDetailsScreen
import com.rindra.navigation.ui.theme.NavigationTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = LoginRoute
                ) {
                    composable<LoginRoute> {
                        LoginScreen(
                            onLoginFinished = {
                                navController.navigate(HomeRoute)
                            }
                        )
                    }
                    composable<HomeRoute> {
                        HomeScreen(
                            onNavigate = {
                                navController.navigate(UserDetailsRoute(userId = 1))
                            }
                        )
                    }
                    composable<UserDetailsRoute> {
                        val args = it.toRoute<UserDetailsRoute>()
                        UserDetailsScreen(userId = args.userId)
                    }
                }
            }
        }
    }
}

@Serializable
object ScreenA

@Serializable
data class ScreenB(
    val name: String
)