package com.example.signify.Screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.signify.R

@Composable
fun WordTranslationScreen(modifier : Modifier = Modifier) {
    FeatureScaffold(
        title = "Word to Sign",
        subtitle = "Translate spoken or typed words into sign-friendly visual output.",
        imageRes = R.drawable.img2,
        accentColor = Color(0xFF1D4ED8),
        buttonText = "Start Translation"
    )
}