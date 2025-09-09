package com.example.typed_navigation.Catalogue

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CatalogueScreen(
    onScreenAClicked: () -> Unit = {},
    onScreenBClicked: () -> Unit = {},
    onScreenCClicked: () -> Unit = {},
    onScreenDClicked: () -> Unit = {}
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Screen Catalogue")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                onScreenAClicked()
            }) {
                Text("Screen A")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                onScreenBClicked()
            }) {
                Text("Screen B")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                onScreenCClicked()
            }) {
                Text("Screen C")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                onScreenDClicked()
            }) {
                Text("Screen D")
            }
        }
    }
}