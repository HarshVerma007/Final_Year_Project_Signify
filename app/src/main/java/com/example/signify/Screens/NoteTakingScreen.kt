package com.example.signify.Screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.signify.R

@Composable
fun NoteTakingScreen(modifier : Modifier = Modifier) {
    FeatureScaffold(
        title = "Smart Note Taking",
        subtitle = "Record speech and generate organized notes you can review later.",
        imageRes = R.drawable.img,
        accentColor = Color(0xFF0F766E),
        buttonText = "Start Capturing"
    )
}