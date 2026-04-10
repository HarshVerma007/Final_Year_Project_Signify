package com.example.signify.Screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.signify.R

@Composable
fun DAvatarScreen(modifier : Modifier = Modifier) {
    FeatureScaffold(
        title = "3D Avatar Studio",
        subtitle = "Build expressive sign avatars from speech and text in a guided flow.",
        imageRes = R.drawable.img3,
        accentColor = Color(0xFFB45309),
        buttonText = "Create Avatar"
    )
}