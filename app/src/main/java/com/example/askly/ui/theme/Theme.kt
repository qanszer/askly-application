package com.example.askly.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    background = DarkBackground,
    onBackground = DarkForeground,
    surface = DarkCard,
    onSurface = DarkCardForeground,
    primary = DarkPrimary,
    onPrimary = DarkPrimaryForeground,
    surfaceDim = LightMuted,
    surfaceVariant = DarkMuted,
    onSurfaceVariant = DarkMutedForeground,
    secondary = DarkAccent,
    onSecondary = DarkAccentForeground,
    outline = DarkBorder,
    outlineVariant = DarkRing
)

private val LightColorScheme = lightColorScheme(
    background = LightBackground,
    onBackground = LightForeground,
    surface = LightCard,
    onSurface = LightCardForeground,
    primary = LightPrimary,
    surfaceDim = DarkMuted,
    onPrimary = LightPrimaryForeground,
    surfaceVariant = LightMuted,
    onSurfaceVariant = LightMutedForeground,
    secondary = LightAccent,
    onSecondary = LightAccentForeground,
    outline = LightBorder,
    outlineVariant = LightRing
)

enum class ThemeSetting {
    System,
    Light,
    Dark
}

object AsklyDimensions {
    val current: Dimensions
        @Composable get() = LocalDimensions.current
}

@Composable
fun AsklyTheme(
    themeSetting: ThemeSetting = ThemeSetting.System,
    fontSize: FontSizeSetting = FontSizeSetting.Medium,
    darkTheme: Boolean = when (themeSetting) {
        ThemeSetting.System -> isSystemInDarkTheme()
        ThemeSetting.Light -> false
        ThemeSetting.Dark -> true
    },
    dynamicColor: Boolean = false,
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

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalDimensions provides remember { Dimensions() },
        LocalAsklyTypography provides remember(fontSize) {
            asklyTypography(fontSize)
        }
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography
        ) {
            ProvideTextStyle(value = Typography.bodyLarge, content = content)
        }
    }
}