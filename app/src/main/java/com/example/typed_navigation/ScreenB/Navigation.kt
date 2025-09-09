package com.example.typed_navigation.ScreenB

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.typed_navigation.ScreenA.ScreenARoute
import kotlinx.serialization.Serializable

@Serializable
object ScreenBRoute

fun NavController.navigateToB(){
    navigate(ScreenBRoute)
}

fun NavGraphBuilder.screenB(
    onCatalogueClicked: () -> Unit = {}
) {
    composable<ScreenBRoute> {
        ScreenB() {
            onCatalogueClicked()
        }
    }
}