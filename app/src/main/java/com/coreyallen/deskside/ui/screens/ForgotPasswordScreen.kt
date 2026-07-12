package com.coreyallen.deskside.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.coreyallen.deskside.ui.components.DesksideScaffold

@Composable
fun ForgotPasswordScreen(
    onBack: () -> Unit
) {
    DesksideScaffold(
        title = "Forgot Password",
        showBack = true,
        onBack = onBack
    ) { padding ->
        var revealed by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) { revealed = true }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = revealed,
                transitionSpec = {
                    (fadeIn() + slideInVertically { it / 10 })
                        .togetherWith(fadeOut() + slideOutVertically { it / 10 })
                },
                label = "forgotTransition"
            ) { state ->
                if (state) {
                    Text(
                        text = "You work in IT! Reset your own password!",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
