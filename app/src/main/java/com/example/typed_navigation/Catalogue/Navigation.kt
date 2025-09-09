package com.example.typed_navigation.Catalogue

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
object CatalogueRoute

fun NavController.navigateToCatalogue() {
    navigate(CatalogueRoute)
}

fun NavGraphBuilder.screenCatalogue(
    onScreenAClicked: () -> Unit = {},
    onScreenBClicked: () -> Unit = {},
    onScreenCClicked: () -> Unit = {},
    onScreenDClicked: () -> Unit = {}
) {
    composable<CatalogueRoute> {
        CatalogueScreen(
            onScreenAClicked = onScreenAClicked,
            onScreenBClicked = onScreenBClicked,
            onScreenCClicked = onScreenCClicked,
            onScreenDClicked = onScreenDClicked
        )
    }
}