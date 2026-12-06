package com.androidharness.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Google-blue–seeded Material 3 palettes.
 *
 * These are the fallback schemes used when wallpaper dynamic color is unavailable or
 * disabled (pre-Android 12 devices, or dynamicColor off). The seed is the Google Blue
 * (#0B57D0) used across Google's Material 3 apps.
 *
 * The tertiary ramp is deliberately a neutral slate instead of the default purple,
 * the UI does not use tertiary for branding, and a purple accent leaking through
 * chips/badges is exactly what made the old design feel noisy.
 */

internal val LightColors = lightColorScheme(
    primary = Color(0xFF263D50),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB4EAFD),
    onPrimaryContainer = Color(0xFF102536),
    secondary = Color(0xFF4A657A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDF3FE),
    onSecondaryContainer = Color(0xFF182C3C),
    tertiary = Color(0xFF3E586C),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD6E6F2),
    onTertiaryContainer = Color(0xFF142430),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF5F9FC),
    onBackground = Color(0xFF0F1923),
    surface = Color(0xFFF5F9FC),
    onSurface = Color(0xFF0F1923),
    surfaceVariant = Color(0xFFE1ECF4),
    onSurfaceVariant = Color(0xFF4A6073),
    outline = Color(0xFF7B90A3),
    outlineVariant = Color(0xFFD3E1EC),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEFF5FA),
    surfaceContainer = Color(0xFFE9F1F7),
    surfaceContainerHigh = Color(0xFFE1ECF4),
    surfaceContainerHighest = Color(0xFFD9E6F0),
    inverseSurface = Color(0xFF1A2735),
    inverseOnSurface = Color(0xFFEBF4FA),
    inversePrimary = Color(0xFF91E0FC),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF91E0FC),
    onPrimary = Color(0xFF102536),
    primaryContainer = Color(0xFF263D50),
    onPrimaryContainer = Color(0xFFB4EAFD),
    secondary = Color(0xFF9AB2C6),
    onSecondary = Color(0xFF1A2C3B),
    secondaryContainer = Color(0xFF223647),
    onSecondaryContainer = Color(0xFFD4E8F7),
    tertiary = Color(0xFF8AA8BF),
    onTertiary = Color(0xFF162634),
    tertiaryContainer = Color(0xFF243848),
    onTertiaryContainer = Color(0xFFCFE2F0),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF101923),
    onBackground = Color(0xFFEBF4FA),
    surface = Color(0xFF101923),
    onSurface = Color(0xFFEBF4FA),
    surfaceVariant = Color(0xFF213142),
    onSurfaceVariant = Color(0xFF9AB2C6),
    outline = Color(0xFF5D768B),
    outlineVariant = Color(0xFF263D50),
    surfaceContainerLowest = Color(0xFF0B1219),
    surfaceContainerLow = Color(0xFF15202C),
    surfaceContainer = Color(0xFF1A2735),
    surfaceContainerHigh = Color(0xFF213142),
    surfaceContainerHighest = Color(0xFF293C50),
    inverseSurface = Color(0xFFEBF4FA),
    inverseOnSurface = Color(0xFF1A2735),
    inversePrimary = Color(0xFF263D50),
    scrim = Color(0xFF000000),
)

/**
 * AMOLED surfaces: the dark scheme with every background role at (or near)
 * true black, where OLED pixels are fully off. Accent and content roles come
 * from the base scheme untouched, so this works over both the static palette
 * and a wallpaper-derived dynamic one.
 */
internal fun ColorScheme.amoledSurfaces(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceVariant = Color(0xFF1B1B1F),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0A0A0C),
    surfaceContainer = Color(0xFF101014),
    surfaceContainerHigh = Color(0xFF16161A),
    surfaceContainerHighest = Color(0xFF1D1D22),
    outlineVariant = Color(0xFF2C2C31),
)

/**
 * The only hardcoded hues in the app: status colors.
 *
 * M3 has no success/warning roles, and status must read the same regardless of the
 * (dynamic, wallpaper-derived) accent, a green "done" and a red "failed" are
 * universal. Everything else in the UI uses theme roles only.
 */
class StatusColors(val success: Color, val warning: Color)

internal val StatusLight = StatusColors(
    success = Color(0xFF157A3E),
    warning = Color(0xFF9A6A00),
)

internal val StatusDark = StatusColors(
    success = Color(0xFF83D69F),
    warning = Color(0xFFF0C97A),
)

val LocalStatusColors = staticCompositionLocalOf { StatusLight }
