package com.coreyallen.deskside.ui.screens

import androidx.compose.runtime.Composable
import com.coreyallen.deskside.ui.components.DesksideScaffold

@Composable
fun HomeScreen(
    onBack: () -> Unit
) {
    DesksideScaffold(
        title = "Home Page",
        showBack = true,
        onBack = onBack
    ) {}
}