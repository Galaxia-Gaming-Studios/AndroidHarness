package com.galaxia.androidharness.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Antigravity-inspired blue/neutral fallback palette.
 *
 * Accent roles are reserved for actions and active state; neutral surfaces keep
 * the workspace calm and readable across Chat, Code, settings and tools.
 */

internal val LightColors = lightColorScheme(
    primary = Color(0xFF4A6572),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDDE8ED),
    onPrimaryContainer = Color(0xFF132833),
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
    background = Color(0xFFF8FAFB),
    onBackground = Color(0xFF1A1E24),
    surface = Color(0xFFF8FAFB),
    onSurface = Color(0xFF1A1E24),
    surfaceVariant = Color(0xFFE8ECF0),
    onSurfaceVariant = Color(0xFF525A62),
    outline = Color(0xFF7A8690),
    outlineVariant = Color(0xFFCDD4DA),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F5F7),
    surfaceContainer = Color(0xFFECF0F3),
    surfaceContainerHigh = Color(0xFFE8ECF0),
    surfaceContainerHighest = Color(0xFFE2E7EC),
    inverseSurface = Color(0xFF25323C),
    inverseOnSurface = Color(0xFFEAF4FA),
    inversePrimary = Color(0xFF91E0FC),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFFA8C8D8),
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
    background = Color(0xFF121416),
    onBackground = Color(0xFFE4E7EA),
    surface = Color(0xFF121416),
    onSurface = Color(0xFFE4E7EA),
    surfaceVariant = Color(0xFF23272C),
    onSurfaceVariant = Color(0xFFB0B6BD),
    outline = Color(0xFF7C8590),
    outlineVariant = Color(0xFF353A40),
    surfaceContainerLowest = Color(0xFF0C0E10),
    surfaceContainerLow = Color(0xFF171A1D),
    surfaceContainer = Color(0xFF1B1F22),
    surfaceContainerHigh = Color(0xFF22262A),
    surfaceContainerHighest = Color(0xFF2B3035),
    inverseSurface = Color(0xFFEAF4FA),
    inverseOnSurface = Color(0xFF17212B),
    inversePrimary = Color(0xFF4A6572),
    scrim = Color(0xFF000000),
)

/** AMOLED surfaces stay true black while accent and content roles remain unchanged. */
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
