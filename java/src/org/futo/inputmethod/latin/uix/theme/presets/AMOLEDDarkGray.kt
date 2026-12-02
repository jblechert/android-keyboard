package org.futo.inputmethod.latin.uix.theme.presets

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import org.futo.inputmethod.latin.R
import org.futo.inputmethod.latin.uix.extendedDarkColorScheme
import org.futo.inputmethod.latin.uix.theme.ThemeOption
import org.futo.inputmethod.latin.uix.theme.selector.ThemePreview

private val darkScheme = extendedDarkColorScheme(
    primary=Color(0xFFE0E0E0),
    onPrimary=Color(0xFF303030),
    primaryContainer=Color(0xFF3A3A3A),
    onPrimaryContainer=Color(0xFFEBEBEB),
    secondary=Color(0xFFCFCFCF),
    onSecondary=Color(0xFF3E3E3E),
    secondaryContainer=Color(0xFF1E1E1E),
    onSecondaryContainer=Color(0xFFA0A0A0),
    tertiary=Color(0xFFF1FFA3),
    onTertiary=Color(0xFF444D12),
    tertiaryContainer=Color(0xFF5A6618),
    onTertiaryContainer=Color(0xFFF9FFD6),
    error=Color(0xFFFA7C75),
    onError=Color(0xFF591A16),
    errorContainer=Color(0xFF8C1D18),
    onErrorContainer=Color(0xFFF9AFA9),
    outline=Color(0xFF9E9E9E),
    outlineVariant=Color(0xFF3B3B3B),
    surface=Color(0xFF000000),
    onSurface=Color(0xFFE6E6E6),
    onSurfaceVariant=Color(0xFFCCCCCC),
    surfaceContainerHighest=Color(0xFF232323),
    shadow=Color(0xFF000000).copy(alpha = 0.7f),
    keyboardSurface=Color(0xFF000000),
    keyboardContainer=Color(0xFF1E1E1E).copy(alpha = 0.6f),
    keyboardContainerVariant=Color(0xFF181818).copy(alpha = 0.2f),
    onKeyboardContainer=Color(0xFFE6E6E6).copy(alpha = 0.8f),
    keyboardPress=Color(0xFF313131),
    keyboardFade0=Color(0xFF000000),
    keyboardFade1=Color(0xFF000000),
    primaryTransparent=Color(0xFFE0E0E0).copy(alpha = 0.3f),
    onSurfaceTransparent=Color(0xFFE6E6E6).copy(alpha = 0.1f),
)

val AMOLEDDarkGray = ThemeOption(
    dynamic = false,
    key = "AMOLEDDarkGray",
    name = R.string.theme_amoled_dark_gray,
    available = { true }
) {
    darkScheme
}

@Composable
@Preview
private fun PreviewTheme() {
    ThemePreview(AMOLEDDarkGray)
}
