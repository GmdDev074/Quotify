package com.zatswahm.quotify.ui.theme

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
import com.zatswahm.quotify.model.ThemeMode

private val DarkColorScheme = darkColorScheme(
    primary = Lavender,
    onPrimary = Midnight,
    secondary = Mint,
    onSecondary = Midnight,
    tertiary = Coral,
    surface = Midnight,
    onSurface = Color.White,
    background = Color(0xFF060912),
    onBackground = Color.White,
    surfaceVariant = Slate,
    onSurfaceVariant = Color(0xFFBFC6D7)
)

private val LightColorScheme = lightColorScheme(
    primary = Iris,
    onPrimary = Color.White,
    secondary = Mint,
    onSecondary = Slate,
    tertiary = Coral,
    background = Sand,
    onBackground = Slate,
    surface = Color.White,
    onSurface = Slate,
    surfaceVariant = Sky,
    onSurfaceVariant = Slate
)

@Composable
fun QuotifyTheme(
    themeMode: ThemeMode,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val useDarkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> systemDark
    }

    val colorScheme = when {
        dynamicColor && themeMode == ThemeMode.SYSTEM && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (useDarkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        useDarkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}