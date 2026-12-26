package `in`.dobro.bible.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import `in`.dobro.bible.data.ReaderThemeMode

@Immutable
data class ReaderPalette(
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val verseNumber: Color,
    val accent: Color,
    val divider: Color,
    val selectionBg: Color,
    val matchBg: Color,
    val matchText: Color,
)

val PaperPalette = ReaderPalette(
    isDark = false,
    background = Color(0xFFFAF8F4),
    surface = Color(0xFFF3EFE6),
    surfaceElevated = Color(0xFFEDE7DA),
    textPrimary = Color(0xFF1E1D1B),
    textSecondary = Color(0xFF6B665E),
    verseNumber = Color(0xFF8C7A60),
    accent = Color(0xFF7A5C38),
    divider = Color(0xFFE5DFD4),
    selectionBg = Color(0xFFEFE6D4),
    matchBg = Color(0xFFEBD9AE),
    matchText = Color(0xFF1E1D1B),
)

val LightPalette = ReaderPalette(
    isDark = false,
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFF6F6F6),
    surfaceElevated = Color(0xFFECECEC),
    textPrimary = Color(0xFF141414),
    textSecondary = Color(0xFF5E5E5E),
    verseNumber = Color(0xFF757575),
    accent = Color(0xFF2C4A6E),
    divider = Color(0xFFE5E5E5),
    selectionBg = Color(0xFFE9F0F8),
    matchBg = Color(0xFFD6E6FA),
    matchText = Color(0xFF141414),
)

val DarkPalette = ReaderPalette(
    isDark = true,
    background = Color(0xFF141414),
    surface = Color(0xFF1C1C1B),
    surfaceElevated = Color(0xFF252422),
    textPrimary = Color(0xFFE5E2DC),
    textSecondary = Color(0xFF918D84),
    verseNumber = Color(0xFF9C8B72),
    accent = Color(0xFFC8A878),
    divider = Color(0xFF2A2926),
    selectionBg = Color(0xFF2A251D),
    matchBg = Color(0xFF4A3D22),
    matchText = Color(0xFFF5EFE2),
)

val LocalReaderPalette = staticCompositionLocalOf { PaperPalette }

@Composable
fun BibleReaderTheme(
    themeMode: ReaderThemeMode,
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val palette = when (themeMode) {
        ReaderThemeMode.SYSTEM -> if (systemDark) DarkPalette else PaperPalette
        ReaderThemeMode.PAPER -> PaperPalette
        ReaderThemeMode.LIGHT -> LightPalette
        ReaderThemeMode.DARK -> DarkPalette
    }

    val colorScheme = if (palette.isDark) {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = Color(0xFF1A150E),
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.background,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surface,
            onSurfaceVariant = palette.textSecondary,
            outline = palette.divider,
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = Color(0xFFFFFFFF),
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.background,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surface,
            onSurfaceVariant = palette.textSecondary,
            outline = palette.divider,
        )
    }

    CompositionLocalProvider(LocalReaderPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}
