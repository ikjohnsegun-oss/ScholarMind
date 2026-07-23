package com.example.ui.theme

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
    primary = PrimaryNavyLight,
    onPrimary = Color.White,
    primaryContainer = PrimaryNavy,
    onPrimaryContainer = Color.White,
    secondary = AcademicGold,
    onSecondary = Color.Black,
    secondaryContainer = AcademicGoldLight,
    onSecondaryContainer = Color.Black,
    background = SurfaceDark,
    onBackground = Color.White,
    surface = SurfaceCardDark,
    onSurface = Color.White,
    surfaceVariant = SurfaceCardDark,
    onSurfaceVariant = TextSlate400,
    outline = BorderSlate200
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryNavy,
    onPrimary = Color.White,
    primaryContainer = TintBlueBg,
    onPrimaryContainer = PrimaryNavy,
    secondary = AcademicGold,
    onSecondary = Color.Black,
    secondaryContainer = TintAmberBg,
    onSecondaryContainer = TintAmberIcon,
    background = SurfaceSlate,
    onBackground = TextPrimaryDark,
    surface = SurfaceCard,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceSlate,
    onSurfaceVariant = TextSlate500,
    outline = BorderSlate200
)

@Composable
fun ScholarMindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep consistent brand identity
    content: @Composable () -> Unit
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
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
