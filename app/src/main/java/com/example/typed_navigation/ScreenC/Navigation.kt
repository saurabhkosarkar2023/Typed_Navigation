package com.example.typed_navigation.ScreenC

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.typed_navigation.ScreenB.ScreenBRoute
import kotlinx.serialization.Serializable

@Serializable
object ScreenCRoute

fun NavController.navigateToC(){
    navigate(ScreenCRoute)
}

fun NavGraphBuilder.screenC(
    onCatalogueClicked: () -> Unit = {}
){
    composable<ScreenCRoute>{
        ScreenC(){
            onCatalogueClicked()
        }
    }
}
