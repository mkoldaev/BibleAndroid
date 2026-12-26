package `in`.dobro.bible.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.dobro.bible.data.BibleMeta
import `in`.dobro.bible.data.ReaderFontFamily
import `in`.dobro.bible.data.ReaderSettings
import `in`.dobro.bible.data.ReaderThemeMode
import `in`.dobro.bible.ui.theme.DarkPalette
import `in`.dobro.bible.ui.theme.LightPalette
import `in`.dobro.bible.ui.theme.LocalReaderPalette
import `in`.dobro.bible.ui.theme.PaperPalette
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppearanceSheet(
    meta: BibleMeta,
    settings: ReaderSettings,
    onFontSizeChange: (Float) -> Unit,
    onFontFamilyChange: (ReaderFontFamily) -> Unit,
    onLineSpacingChange: (Float) -> Unit,
    onThemeModeChange: (ReaderThemeMode) -> Unit,
    onReset: () -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalReaderPalette.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = palette.background,
        contentColor = palette.textPrimary,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
        ) {
            // Заголовок + Сброс
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = meta.str("ui_typography_title", "Reading Appearance"),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.textPrimary,
                )
                TextButton(onClick = onReset) {
                    Text(
                        text = meta.str("ui_reset", "Reset"),
                        fontSize = 13.sp,
                        color = palette.accent,
                    )
                }
            }

            HorizontalDivider(color = palette.divider, thickness = 0.5.dp)
            Spacer(modifier = Modifier.height(16.dp))

            // Размер шрифта (дефолт 15 pt, диапазон 12..34 pt)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = meta.str("ui_font_size", "Font size"),
                    fontSize = 13.sp,
                    color = palette.textSecondary,
                )
                Text(
                    text = "${settings.fontSizeSp.roundToInt()} pt",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.textPrimary,
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StepButton(
                    label = "A−",
                    enabled = settings.fontSizeSp > ReaderSettings.MIN_FONT_SIZE_SP,
                    onClick = { onFontSizeChange((settings.fontSizeSp - 1f).roundToInt().toFloat()) },
                )
                Slider(
                    value = settings.fontSizeSp,
                    onValueChange = { onFontSizeChange(it.roundToInt().toFloat()) },
                    valueRange = ReaderSettings.MIN_FONT_SIZE_SP..ReaderSettings.MAX_FONT_SIZE_SP,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = palette.accent,
                        activeTrackColor = palette.accent,
                        inactiveTrackColor = palette.divider,
                    ),
                )
                StepButton(
                    label = "A+",
                    enabled = settings.fontSizeSp < ReaderSettings.MAX_FONT_SIZE_SP,
                    onClick = { onFontSizeChange((settings.fontSizeSp + 1f).roundToInt().toFloat()) },
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Гарнитура (Serif / Sans)
            Text(
                text = meta.str("ui_font_family", "Typeface"),
                fontSize = 13.sp,
                color = palette.textSecondary,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ChoicePill(
                    label = meta.str("ui_font_serif", "Serif"),
                    selected = settings.fontFamily == ReaderFontFamily.SERIF,
                    fontFamily = FontFamily.Serif,
                    onClick = { onFontFamilyChange(ReaderFontFamily.SERIF) },
                    modifier = Modifier.weight(1f),
                )
                ChoicePill(
                    label = meta.str("ui_font_sans", "Sans"),
                    selected = settings.fontFamily == ReaderFontFamily.SANS,
                    fontFamily = FontFamily.SansSerif,
                    onClick = { onFontFamilyChange(ReaderFontFamily.SANS) },
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Межстрочный интервал
            Text(
                text = meta.str("ui_line_spacing", "Line spacing"),
                fontSize = 13.sp,
                color = palette.textSecondary,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                listOf(1.45f to "1.45×", 1.6f to "1.6×", 1.85f to "1.85×").forEach { (value, label) ->
                    ChoicePill(
                        label = label,
                        selected = kotlin.math.abs(settings.lineHeightMultiplier - value) < 0.05f,
                        fontFamily = FontFamily.SansSerif,
                        onClick = { onLineSpacingChange(value) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Тема
            Text(
                text = meta.str("ui_theme", "Theme"),
                fontSize = 13.sp,
                color = palette.textSecondary,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ThemeSwatch(
                    label = meta.str("ui_theme_system", "Auto"),
                    bg = PaperPalette.background,
                    fg = DarkPalette.background,
                    splitHalf = true,
                    selected = settings.themeMode == ReaderThemeMode.SYSTEM,
                    onClick = { onThemeModeChange(ReaderThemeMode.SYSTEM) },
                    modifier = Modifier.weight(1f),
                )
                ThemeSwatch(
                    label = meta.str("ui_theme_paper", "Paper"),
                    bg = PaperPalette.background,
                    fg = PaperPalette.textPrimary,
                    splitHalf = false,
                    selected = settings.themeMode == ReaderThemeMode.PAPER,
                    onClick = { onThemeModeChange(ReaderThemeMode.PAPER) },
                    modifier = Modifier.weight(1f),
                )
                ThemeSwatch(
                    label = meta.str("ui_theme_light", "Light"),
                    bg = LightPalette.background,
                    fg = LightPalette.textPrimary,
                    splitHalf = false,
                    selected = settings.themeMode == ReaderThemeMode.LIGHT,
                    onClick = { onThemeModeChange(ReaderThemeMode.LIGHT) },
                    modifier = Modifier.weight(1f),
                )
                ThemeSwatch(
                    label = meta.str("ui_theme_dark", "Dark"),
                    bg = DarkPalette.background,
                    fg = DarkPalette.textPrimary,
                    splitHalf = false,
                    selected = settings.themeMode == ReaderThemeMode.DARK,
                    onClick = { onThemeModeChange(ReaderThemeMode.DARK) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun StepButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val palette = LocalReaderPalette.current
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        color = palette.surface,
        border = BorderStroke(0.5.dp, palette.divider),
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = if (enabled) palette.textPrimary else palette.textSecondary.copy(alpha = 0.4f),
            )
        }
    }
}

@Composable
private fun ChoicePill(
    label: String,
    selected: Boolean,
    fontFamily: FontFamily,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalReaderPalette.current
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = if (selected) palette.selectionBg else palette.surface,
        border = BorderStroke(if (selected) 1.dp else 0.5.dp, if (selected) palette.accent else palette.divider),
    ) {
        Box(
            modifier = Modifier.padding(vertical = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontFamily = fontFamily,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (selected) palette.accent else palette.textPrimary,
            )
        }
    }
}

@Composable
private fun ThemeSwatch(
    label: String,
    bg: Color,
    fg: Color,
    splitHalf: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalReaderPalette.current
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(bg)
                .border(
                    width = if (selected) 2.dp else 1.dp,
                    color = if (selected) palette.accent else palette.divider,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (splitHalf) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(width = 19.dp, height = 38.dp)
                        .background(fg),
                )
            } else {
                Text(
                    text = "Aa",
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium,
                    color = fg,
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) palette.accent else palette.textSecondary,
        )
    }
}
