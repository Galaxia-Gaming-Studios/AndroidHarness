package com.androidharness.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Sky-blue Material 3 fallback palette used when a custom palette is not selected.
 *
 * The light and dark ramps share the same neutral surfaces and accessible foreground
 * roles, so the app keeps a consistent identity across Chat, Code, settings and tools.
 */

internal val LightColors = lightColorScheme(
    primary = Color(0xFF345E78),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD4EBF5),
    onPrimaryContainer = Color(0xFF102B3B),
    secondary = Color(0xFF4C6573),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCEAF0),
    onSecondaryContainer = Color(0xFF182C37),
    tertiary = Color(0xFF586477),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE0E6F2),
    onTertiaryContainer = Color(0xFF202A3A),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    background = Color(0xFFF5F9FC),
    onBackground = Color(0xFF17212B),
    surface = Color(0xFFF5F9FC),
    onSurface = Color(0xFF17212B),
    surfaceVariant = Color(0xFFE3EBF0),
    onSurfaceVariant = Color(0xFF4D5964),
    outline = Color(0xFF6D7F8C),
    outlineVariant = Color(0xFFC7D4DC),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEEF4F8),
    surfaceContainer = Color(0xFFE8F0F5),
    surfaceContainerHigh = Color(0xFFE3EBF0),
    surfaceContainerHighest = Color(0xFFDDE7EE),
    inverseSurface = Color(0xFF25323C),
    inverseOnSurface = Color(0xFFEAF4FA),
    inversePrimary = Color(0xFF91E0FC),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF91E0FC),
    onPrimary = Color(0xFF082B3A),
    primaryContainer = Color(0xFF23475C),
    onPrimaryContainer = Color(0xFFD4EBF5),
    secondary = Color(0xFFA8C5D2),
    onSecondary = Color(0xFF172A35),
    secondaryContainer = Color(0xFF25404D),
    onSecondaryContainer = Color(0xFFDCEAF0),
    tertiary = Color(0xFFBBC7E0),
    onTertiary = Color(0xFF252B3A),
    tertiaryContainer = Color(0xFF343849),
    onTertiaryContainer = Color(0xFFE0E6F2),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
    background = Color(0xFF101923),
    onBackground = Color(0xFFEAF4FA),
    surface = Color(0xFF101923),
    onSurface = Color(0xFFEAF4FA),
    surfaceVariant = Color(0xFF273642),
    onSurfaceVariant = Color(0xFFB4C2CC),
    outline = Color(0xFF8295A1),
    outlineVariant = Color(0xFF3A4B57),
    surfaceContainerLowest = Color(0xFF0B1219),
    surfaceContainerLow = Color(0xFF151F29),
    surfaceContainer = Color(0xFF192633),
    surfaceContainerHigh = Color(0xFF202E3A),
    surfaceContainerHighest = Color(0xFF2A3945),
    inverseSurface = Color(0xFFEAF4FA),
    inverseOnSurface = Color(0xFF17212B),
    inversePrimary = Color(0xFF345E78),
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
 * Status hues remain independent of the selected palette so success and warning
 * states keep a stable meaning throughout the app.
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
