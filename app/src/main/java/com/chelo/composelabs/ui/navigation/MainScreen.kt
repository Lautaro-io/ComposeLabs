package com.chelo.composelabs.ui.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MainScreen(navigate: () -> Unit) {
    Scaffold (topBar = { TopAppBar(title = { Text("ComposeLabs") }) }){innerPadding ->
        Text(text = "Hello ComposeLabs")

    }
}