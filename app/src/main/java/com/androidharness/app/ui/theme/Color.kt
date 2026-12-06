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
    primary = Color(0xFF3B5B75),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6EAF8),
    onPrimaryContainer = Color(0xFF162C3D),
    secondary = Color(0xFF5C6F68),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCEBE4),
    onSecondaryContainer = Color(0xFF1C2D26),
    tertiary = Color(0xFF7A6374),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFEFE4EC),
    onTertiaryContainer = Color(0xFF2D1F29),
    error = Color(0xFFB84A4A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9E2E2),
    onErrorContainer = Color(0xFF4A1515),
    background = Color(0xFFFAF8F5),
    onBackground = Color(0xFF1F2429),
    surface = Color(0xFFFAF8F5),
    onSurface = Color(0xFF1F2429),
    surfaceVariant = Color(0xFFE6E2DA),
    onSurfaceVariant = Color(0xFF5A626A),
    outline = Color(0xFF8C9298),
    outlineVariant = Color(0xFFE2DDD5),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF4F1EC),
    surfaceContainer = Color(0xFFEDEAE3),
    surfaceContainerHigh = Color(0xFFE6E2DA),
    surfaceContainerHighest = Color(0xFFDFDBD2),
    inverseSurface = Color(0xFF23282E),
    inverseOnSurface = Color(0xFFF4F1EC),
    inversePrimary = Color(0xFFA8D5EE),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFFA8D5EE),
    onPrimary = Color(0xFF142838),
    primaryContainer = Color(0xFF263D50),
    onPrimaryContainer = Color(0xFFD6EAF8),
    secondary = Color(0xFFA8C5B8),
    onSecondary = Color(0xFF1A2B24),
    secondaryContainer = Color(0xFF263B35),
    onSecondaryContainer = Color(0xFFDCEBE4),
    tertiary = Color(0xFFCBB4C5),
    onTertiary = Color(0xFF2B1D27),
    tertiaryContainer = Color(0xFF382D36),
    onTertiaryContainer = Color(0xFFEFE4EC),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
    background = Color(0xFF14171A),
    onBackground = Color(0xFFECE9E4),
    surface = Color(0xFF14171A),
    onSurface = Color(0xFFECE9E4),
    surfaceVariant = Color(0xFF282E35),
    onSurfaceVariant = Color(0xFFA3AAB2),
    outline = Color(0xFF6D757E),
    outlineVariant = Color(0xFF2C333B),
    surfaceContainerLowest = Color(0xFF0F1214),
    surfaceContainerLow = Color(0xFF1B1F24),
    surfaceContainer = Color(0xFF21262C),
    surfaceContainerHigh = Color(0xFF282E35),
    surfaceContainerHighest = Color(0xFF303740),
    inverseSurface = Color(0xFFECE9E4),
    inverseOnSurface = Color(0xFF1F2429),
    inversePrimary = Color(0xFF3B5B75),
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
