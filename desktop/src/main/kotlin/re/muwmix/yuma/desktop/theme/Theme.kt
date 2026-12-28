/*
 * YumaPlayer Desktop (2026) | Modified work by MuwMix / GPL-3.0 License
 */

package re.muwmix.yuma.desktop.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.ResourceFont
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PoppinsFamily: FontFamily = runCatching {
    FontFamily(
        ResourceFont("fonts/poppins.ttf", FontWeight.Normal, FontStyle.Normal),
        ResourceFont("fonts/google_sans_bold.ttf", FontWeight.Bold, FontStyle.Normal),
        ResourceFont("fonts/google_sans_regular.ttf", FontWeight.Medium, FontStyle.Normal),
    )
}.getOrElse { FontFamily.SansSerif }

val GoogleSansFamily: FontFamily = runCatching {
    FontFamily(
        ResourceFont("fonts/google_sans_regular.ttf", FontWeight.Normal, FontStyle.Normal),
        ResourceFont("fonts/google_sans_bold.ttf", FontWeight.Bold, FontStyle.Normal),
        ResourceFont("fonts/google_sans_bold.ttf", FontWeight.SemiBold, FontStyle.Normal),
        ResourceFont("fonts/google_sans_bold.ttf", FontWeight.Medium, FontStyle.Normal),
    )
}.getOrElse { FontFamily.SansSerif }

val LyricsFamily: FontFamily = runCatching {
    FontFamily(
        ResourceFont("fonts/sfprodisplaybold.ttf", FontWeight.Normal, FontStyle.Normal),
        ResourceFont("fonts/sfprodisplaybold.ttf", FontWeight.Bold, FontStyle.Normal),
    )
}.getOrElse { FontFamily.SansSerif }

@Immutable
data class YumaPalette(
    val background: Color,
    val backgroundElevated: Color,
    val surface: Color,
    val surfaceHigh: Color,
    val surfaceHigher: Color,
    val glass: Color,
    val glassBorder: Color,
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val tertiary: Color,
    val accent: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val success: Color,
    val error: Color,
    val divider: Color,
    val gradientPrimary: Brush,
    val gradientHero: Brush,
    val isDark: Boolean,
)

private val DarkPalette = YumaPalette(
    background = Color(0xFF08080C),
    backgroundElevated = Color(0xFF0E0E15),
    surface = Color(0xFF14141D),
    surfaceHigh = Color(0xFF1C1C28),
    surfaceHigher = Color(0xFF252533),
    glass = Color(0xB31A1A26),
    glassBorder = Color(0x26FFFFFF),
    primary = Color(0xFFF26B7A),
    onPrimary = Color(0xFF2B050B),
    secondary = Color(0xFFFFB4BE),
    tertiary = Color(0xFFA99CFF),
    accent = Color(0xFF6FE3F2),
    textPrimary = Color(0xFFF4F3F8),
    textSecondary = Color(0xB8F4F3F8),
    textTertiary = Color(0x80F4F3F8),
    success = Color(0xFF6EE7A8),
    error = Color(0xFFFF7A86),
    divider = Color(0x1FFFFFFF),
    gradientPrimary = Brush.linearGradient(listOf(Color(0xFFF26B7A), Color(0xFFFF9C7A), Color(0xFFB18CFF))),
    gradientHero = Brush.linearGradient(listOf(Color(0xFF2B1624), Color(0xFF0E0E15), Color(0xFF08080C))),
    isDark = true,
)

private val LightPalette = YumaPalette(
    background = Color(0xFFF7F5FA),
    backgroundElevated = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    surfaceHigh = Color(0xFFF0EDF5),
    surfaceHigher = Color(0xFFE7E2F0),
    glass = Color(0xD9FFFFFF),
    glassBorder = Color(0x1F2B1830),
    primary = Color(0xFFB3384D),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF8B4A56),
    tertiary = Color(0xFF6A57C8),
    accent = Color(0xFF137C8B),
    textPrimary = Color(0xFF17141D),
    textSecondary = Color(0xB317141D),
    textTertiary = Color(0x8017141D),
    success = Color(0xFF1B8A57),
    error = Color(0xFFBA1A1A),
    divider = Color(0x1F17141D),
    gradientPrimary = Brush.linearGradient(listOf(Color(0xFFB3384D), Color(0xFFE06B55), Color(0xFF6A57C8))),
    gradientHero = Brush.linearGradient(listOf(Color(0xFFFFE1E6), Color(0xFFF7F5FA), Color(0xFFF7F5FA))),
    isDark = false,
)

val LocalYumaPalette = staticCompositionLocalOf { DarkPalette }

object YumaThemeColors {
    val palette: YumaPalette
        @Composable get() = LocalYumaPalette.current
}

private fun buildTypography(): Typography {
    fun style(size: Int, weight: FontWeight = FontWeight.Normal, line: Int = (size * 1.35f).toInt(), spacing: Double = 0.0) =
        TextStyle(
            fontFamily = GoogleSansFamily,
            fontWeight = weight,
            fontSize = size.sp,
            lineHeight = line.sp,
            letterSpacing = spacing.sp,
        )

    return Typography(
        displayLarge = style(57, FontWeight.Bold, 64, -0.5),
        displayMedium = style(45, FontWeight.Bold, 52, -0.3),
        displaySmall = style(36, FontWeight.Bold, 44),
        headlineLarge = style(32, FontWeight.Bold, 40),
        headlineMedium = style(28, FontWeight.Bold, 36),
        headlineSmall = style(24, FontWeight.SemiBold, 32),
        titleLarge = style(22, FontWeight.SemiBold, 28),
        titleMedium = style(16, FontWeight.SemiBold, 24, 0.1),
        titleSmall = style(14, FontWeight.SemiBold, 20, 0.1),
        bodyLarge = style(16, FontWeight.Normal, 24, 0.15),
        bodyMedium = style(14, FontWeight.Normal, 20, 0.15),
        bodySmall = style(12, FontWeight.Normal, 16, 0.2),
        labelLarge = style(14, FontWeight.SemiBold, 20, 0.1),
        labelMedium = style(12, FontWeight.Medium, 16, 0.3),
        labelSmall = style(11, FontWeight.Medium, 16, 0.3),
    )
}

private val AppTypography = buildTypography()

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun YumaDesktopTheme(darkTheme: Boolean = true, content: @Composable () -> Unit) {
    val palette = if (darkTheme) DarkPalette else LightPalette
    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = palette.primary,
            onPrimary = palette.onPrimary,
            primaryContainer = Color(0xFF5A1F2A),
            onPrimaryContainer = Color(0xFFFFD9DD),
            secondary = palette.secondary,
            onSecondary = Color(0xFF3B0912),
            secondaryContainer = Color(0xFF4A2530),
            onSecondaryContainer = Color(0xFFFFD9DE),
            tertiary = palette.tertiary,
            onTertiary = Color(0xFF1D0F4F),
            tertiaryContainer = Color(0xFF3B2D7A),
            onTertiaryContainer = Color(0xFFE7DEFF),
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.surface,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surfaceHigh,
            onSurfaceVariant = palette.textSecondary,
            surfaceContainerLowest = palette.background,
            surfaceContainerLow = palette.backgroundElevated,
            surfaceContainer = palette.surface,
            surfaceContainerHigh = palette.surfaceHigh,
            surfaceContainerHighest = palette.surfaceHigher,
            outline = Color(0xFF6B6878),
            outlineVariant = palette.divider,
            error = palette.error,
            onError = Color(0xFF3B0006),
        )
    } else {
        lightColorScheme(
            primary = palette.primary,
            onPrimary = palette.onPrimary,
            primaryContainer = Color(0xFFFFD9DD),
            onPrimaryContainer = Color(0xFF3F0010),
            secondary = palette.secondary,
            onSecondary = palette.onPrimary,
            secondaryContainer = Color(0xFFFFD9DE),
            onSecondaryContainer = Color(0xFF2F0A12),
            tertiary = palette.tertiary,
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFE7DEFF),
            onTertiaryContainer = Color(0xFF1D0F4F),
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.surface,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surfaceHigh,
            onSurfaceVariant = palette.textSecondary,
            surfaceContainerLowest = palette.backgroundElevated,
            surfaceContainerLow = palette.background,
            surfaceContainer = palette.surface,
            surfaceContainerHigh = palette.surfaceHigh,
            surfaceContainerHighest = palette.surfaceHigher,
            outline = Color(0xFF8A8494),
            outlineVariant = palette.divider,
            error = palette.error,
            onError = Color.White,
        )
    }

    CompositionLocalProvider(LocalYumaPalette provides palette) {
        MaterialTheme(colorScheme = scheme, typography = AppTypography, shapes = AppShapes, content = content)
    }
}
