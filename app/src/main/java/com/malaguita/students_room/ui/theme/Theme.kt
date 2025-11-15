package com.malaguita.students_room.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = MutedTeal,
    onPrimary = Black,
    primaryContainer = BlueSlate,
    onPrimaryContainer = MintCream,
    secondary = BananaCream,
    onSecondary = Black,
    secondaryContainer = MutedTealDark,
    onSecondaryContainer = MintCream,
    tertiary = BananaCream,
    onTertiary = Black,
    background = Color(0xFF1A1A1A),
    onBackground = MintCream,
    surface = Color(0xFF252525),
    onSurface = MintCream,
    surfaceVariant = BlueSlate,
    onSurfaceVariant = MintCream,
    error = Color(0xFFFF6B6B),
    onError = Black
)

private val LightColorScheme = lightColorScheme(
    primary = BlueSlate,
    onPrimary = MintCream,
    primaryContainer = MutedTeal,
    onPrimaryContainer = Black,
    secondary = BananaCream,
    onSecondary = Black,
    secondaryContainer = MutedTeal,
    onSecondaryContainer = Black,
    tertiary = MutedTealDark,
    onTertiary = MintCream,
    background = MintCream,
    onBackground = Black,
    surface = Color.White,
    onSurface = Black,
    surfaceVariant = Color(0xFFE8F0E5),
    onSurfaceVariant = BlueSlate,
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun Students_roomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}