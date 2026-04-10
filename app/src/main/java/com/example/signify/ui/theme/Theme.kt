package com.example.signify.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Emerald90,
    secondary = SlateBlue90,
    tertiary = Coral90,
    background = Color(0xFF0F172A),
    surface = Color(0xFF1E293B),
    onPrimary = Color(0xFF032C29),
    onSecondary = Color(0xFF0A153A),
    onTertiary = Color(0xFF471809),
    onBackground = Color(0xFFE8EDF8),
    onSurface = Color(0xFFE8EDF8),
    outline = Color(0xFF445167)
)

private val LightColorScheme = lightColorScheme(
    primary = Emerald40,
    secondary = SlateBlue40,
    tertiary = Coral40,
    background = AppBackground,
    surface = AppSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    outline = AppOutline
)

@Composable
fun SignifyTheme(
    darkTheme : Boolean = isSystemInDarkTheme() ,
    // Dynamic color is available on Android 12+
    dynamicColor : Boolean = false ,
    content : @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme ,
        typography = Typography ,
        content = content
    )
}