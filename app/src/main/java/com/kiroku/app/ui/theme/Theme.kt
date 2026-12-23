package com.kiroku.app.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.kiroku.app.R
import kotlin.math.roundToInt

val OutfitFontFamily = FontFamily(
    Font(R.font.outfit_regular, FontWeight.Normal),
    Font(R.font.outfit_medium, FontWeight.Medium),
    Font(R.font.outfit_semibold, FontWeight.SemiBold),
    Font(R.font.outfit_bold, FontWeight.Bold)
)

val KiwiMaruFontFamily = FontFamily(
    Font(R.font.kiwi_maru_light, FontWeight.Light),
    Font(R.font.kiwi_maru_regular, FontWeight.Normal),
    Font(R.font.kiwi_maru_medium, FontWeight.Medium)
)

@Composable
fun rememberAnimatedOutfitFontFamily(
    targetWeight: Int,
    label: String = "outfit_wght"
): FontFamily {
    val animatedWeight by animateFloatAsState(
        targetValue = targetWeight.toFloat(),
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = label
    )
    val quantizedWeight = ((animatedWeight / 10f).roundToInt() * 10).coerceIn(100, 900)
    return remember(quantizedWeight) {
        FontFamily(
            Font(
                resId = R.font.outfit_variable,
                variationSettings = FontVariation.Settings(
                    FontVariation.weight(quantizedWeight)
                )
            )
        )
    }
}

val KirokuTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = KiwiMaruFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 36.sp,
        lineHeight = 44.sp
    ),
    titleLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 24.sp
    ),
    labelLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.2.sp
    ),
    labelMedium = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
private fun washColor(target: Color, spec: FiniteAnimationSpec<Color>): Color =
    animateColorAsState(targetValue = target, animationSpec = spec, label = "monet_wash").value

@Composable
private fun rememberWashedColorScheme(
    target: ColorScheme,
    spec: FiniteAnimationSpec<Color>
): ColorScheme = target.copy(
    primary = washColor(target.primary, spec),
    onPrimary = washColor(target.onPrimary, spec),
    primaryContainer = washColor(target.primaryContainer, spec),
    onPrimaryContainer = washColor(target.onPrimaryContainer, spec),
    secondary = washColor(target.secondary, spec),
    onSecondary = washColor(target.onSecondary, spec),
    secondaryContainer = washColor(target.secondaryContainer, spec),
    onSecondaryContainer = washColor(target.onSecondaryContainer, spec),
    tertiary = washColor(target.tertiary, spec),
    onTertiary = washColor(target.onTertiary, spec),
    tertiaryContainer = washColor(target.tertiaryContainer, spec),
    onTertiaryContainer = washColor(target.onTertiaryContainer, spec),
    background = washColor(target.background, spec),
    onBackground = washColor(target.onBackground, spec),
    surface = washColor(target.surface, spec),
    onSurface = washColor(target.onSurface, spec),
    surfaceVariant = washColor(target.surfaceVariant, spec),
    onSurfaceVariant = washColor(target.onSurfaceVariant, spec),
    error = washColor(target.error, spec),
    onError = washColor(target.onError, spec),
    errorContainer = washColor(target.errorContainer, spec),
    onErrorContainer = washColor(target.onErrorContainer, spec),
    outline = washColor(target.outline, spec),
    outlineVariant = washColor(target.outlineVariant, spec),
    surfaceContainerLowest = washColor(target.surfaceContainerLowest, spec),
    surfaceContainerLow = washColor(target.surfaceContainerLow, spec),
    surfaceContainer = washColor(target.surfaceContainer, spec),
    surfaceContainerHigh = washColor(target.surfaceContainerHigh, spec),
    surfaceContainerHighest = washColor(target.surfaceContainerHighest, spec)
)

@Composable
fun KirokuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val targetScheme = if (darkTheme) {
        dynamicDarkColorScheme(context)
    } else {
        dynamicLightColorScheme(context)
    }
    val motionScheme = remember { MotionScheme.expressive() }
    val washedScheme = rememberWashedColorScheme(
        target = targetScheme,
        spec = motionScheme.defaultEffectsSpec()
    )

    MaterialExpressiveTheme(
        colorScheme = washedScheme,
        motionScheme = motionScheme,
        typography = KirokuTypography,
        content = content
    )
}
