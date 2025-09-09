package com.example.typed_navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.typed_navigation.Catalogue.CatalogueRoute
import com.example.typed_navigation.Catalogue.navigateToCatalogue
import com.example.typed_navigation.Catalogue.screenCatalogue
import com.example.typed_navigation.ScreenA.ScreenARoute
import com.example.typed_navigation.ScreenA.navigateToA
import com.example.typed_navigation.ScreenA.screenA
import com.example.typed_navigation.ScreenB.navigateToB
import com.example.typed_navigation.ScreenB.screenB
import com.example.typed_navigation.ScreenC.navigateToC
import com.example.typed_navigation.ScreenC.screenC
import com.example.typed_navigation.ScreenD.navigateToD
import com.example.typed_navigation.ScreenD.screenD
import com.example.typed_navigation.ui.theme.Typed_NavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Typed_NavigationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navigation(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Navigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = CatalogueRoute
    ) {
        screenCatalogue(
            onScreenAClicked = navController::navigateToA,
            onScreenBClicked = navController::navigateToB,
            onScreenCClicked = navController::navigateToC,
            onScreenDClicked = navController::navigateToD,
        )
        screenA(navController::navigateToCatalogue)
        screenB(navController::navigateToCatalogue)
        screenC(navController::navigateToCatalogue)
        screenD(navController::navigateToCatalogue)
    }
}