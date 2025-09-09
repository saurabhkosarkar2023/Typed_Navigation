package com.example.typed_navigation.ScreenA

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object ScreenARoute

fun NavController.navigateToA(){
    navigate(ScreenARoute)
}

fun NavGraphBuilder.screenA(
    onCatalogueClicked: () -> Unit = {}
) {
    composable<ScreenARoute> {
        ScreenA() {
            onCatalogueClicked()
        }
    }

}