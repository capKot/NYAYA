package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val NyayaDarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = NavyDeep,
    primaryContainer = GoldContainerDark,
    onPrimaryContainer = GoldLight,
    secondary = GoldLight,
    onSecondary = NavyDeep,
    secondaryContainer = NavySurfaceHighest,
    onSecondaryContainer = IvoryTextOnDark,
    tertiary = StatusEnactedDark,
    onTertiary = NavyDeep,
    background = NavyPrimary,
    onBackground = IvoryTextOnDark,
    surface = NavyPrimary,
    onSurface = IvoryTextOnDark,
    surfaceVariant = NavySurface,
    onSurfaceVariant = IvoryMutedOnDark,
    surfaceContainerLowest = NavyDeep,
    surfaceContainerLow = NavySurface,
    surfaceContainer = NavySurfaceElevated,
    surfaceContainerHigh = NavySurfaceHighest,
    surfaceContainerHighest = NavyBorder,
    outline = NavyBorder,
    outlineVariant = NavySurfaceHighest,
    error = StatusRepealedDark,
    onError = NavyDeep
)

private val NyayaLightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = IvoryCard,
    primaryContainer = GoldContainerLight,
    onPrimaryContainer = InkPrimary,
    secondary = GoldDark,
    onSecondary = IvoryCard,
    secondaryContainer = IvorySubtle,
    onSecondaryContainer = InkPrimary,
    tertiary = StatusEnacted,
    onTertiary = IvoryCard,
    background = IvoryBase,
    onBackground = InkPrimary,
    surface = IvoryBase,
    onSurface = InkPrimary,
    surfaceVariant = IvorySubtle,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLowest = IvoryCard,
    surfaceContainerLow = IvoryBase,
    surfaceContainer = IvoryCard,
    surfaceContainerHigh = IvorySubtle,
    surfaceContainerHighest = IvoryBorder,
    outline = IvoryBorder,
    outlineVariant = IvorySubtle,
    error = StatusRepealed,
    onError = IvoryCard
)

val NyayaShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

data class NyayaSemanticColors(
    val goldAccent: Color,
    val enacted: Color,
    val amended: Color,
    val repealed: Color,
    val historical: Color,
    val isDark: Boolean
)

val LocalNyayaColors = staticCompositionLocalOf {
    NyayaSemanticColors(
        goldAccent = GoldPrimary,
        enacted = StatusEnactedDark,
        amended = StatusAmendedDark,
        repealed = StatusRepealedDark,
        historical = StatusHistoricalDark,
        isDark = true
    )
}

@Composable
fun NyayaTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) NyayaDarkColorScheme else NyayaLightColorScheme
    val semanticColors = if (darkTheme) {
        NyayaSemanticColors(
            goldAccent = GoldPrimary,
            enacted = StatusEnactedDark,
            amended = StatusAmendedDark,
            repealed = StatusRepealedDark,
            historical = StatusHistoricalDark,
            isDark = true
        )
    } else {
        NyayaSemanticColors(
            goldAccent = GoldDark,
            enacted = StatusEnacted,
            amended = StatusAmended,
            repealed = StatusRepealed,
            historical = StatusHistorical,
            isDark = false
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalNyayaColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NyayaTypography,
            shapes = NyayaShapes,
            content = content
        )
    }
}
