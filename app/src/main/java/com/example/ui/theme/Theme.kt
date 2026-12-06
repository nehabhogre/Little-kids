package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KidsLightColorScheme = lightColorScheme(
    primary = ChampionGold,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFF3CD),
    onPrimaryContainer = Color(0xFF5F4300),
    secondary = SkyBluePrimary,
    onSecondary = Color.White,
    secondaryContainer = SkyBlueLight,
    onSecondaryContainer = Color(0xFF003657),
    tertiary = CoralFun,
    onTertiary = Color.White,
    tertiaryContainer = CoralLight,
    onTertiaryContainer = Color(0xFF5C1400),
    background = KidsBackground,
    onBackground = KidsTextPrimary,
    surface = KidsCardSurface,
    onSurface = KidsTextPrimary,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = KidsTextSecondary,
    outline = SoftBorder
)

private val KidsDarkColorScheme = darkColorScheme(
    primary = ChampionGold,
    onPrimary = Color(0xFF2E2000),
    secondary = SkyBluePrimary,
    onSecondary = Color.White,
    tertiary = CoralFun,
    onTertiary = Color.White,
    background = Color(0xFF121826),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC),
    outline = Color(0xFF334155)
)

@Composable
fun LittleChampionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) KidsDarkColorScheme else KidsLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
