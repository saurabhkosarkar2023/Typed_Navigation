package com.example.typed_navigation.ScreenD

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.typed_navigation.Catalogue.CatalogueRoute
import com.example.typed_navigation.ScreenA.ScreenARoute
import com.example.typed_navigation.ScreenB.ScreenBRoute
import kotlinx.serialization.Serializable

@Serializable
object ScreenDRoute

fun NavController.navigateToD(){
    navigate(ScreenDRoute)
}

fun NavGraphBuilder.screenD(
    onCatalogueClicked: () -> Unit = {}
) {
    composable<ScreenDRoute> {
        ScreenD() {
            onCatalogueClicked()
        }
    }
}
