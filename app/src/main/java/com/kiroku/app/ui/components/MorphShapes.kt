package com.kiroku.app.ui.components

import android.graphics.Matrix
import android.graphics.RectF
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.toPath
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

private data class BurstParticleSpec(
    val shape: RoundedPolygon,
    val angleDeg: Float,
    val distanceDp: Dp,
    val sizeDp: Dp,
    val spinDeg: Float,
    val colorRole: Int,
    val delayFraction: Float
)

private val DoneBurstSpecs = listOf(
    BurstParticleSpec(MaterialShapes.Sunny, angleDeg = -145f, distanceDp = 34.dp, sizeDp = 10.dp, spinDeg = -105f, colorRole = 0, delayFraction = 0.00f),
    BurstParticleSpec(MaterialShapes.Cookie9Sided, angleDeg = -90f, distanceDp = 32.dp, sizeDp = 9.dp, spinDeg = 95f, colorRole = 1, delayFraction = 0.03f),
    BurstParticleSpec(MaterialShapes.SoftBurst, angleDeg = -35f, distanceDp = 36.dp, sizeDp = 11.dp, spinDeg = -90f, colorRole = 2, delayFraction = 0.02f),
    BurstParticleSpec(MaterialShapes.Clover4Leaf, angleDeg = 20f, distanceDp = 32.dp, sizeDp = 9.dp, spinDeg = 110f, colorRole = 0, delayFraction = 0.05f),
    BurstParticleSpec(MaterialShapes.Flower, angleDeg = 75f, distanceDp = 30.dp, sizeDp = 10.dp, spinDeg = -95f, colorRole = 1, delayFraction = 0.04f),
    BurstParticleSpec(MaterialShapes.VerySunny, angleDeg = 135f, distanceDp = 34.dp, sizeDp = 9.dp, spinDeg = 115f, colorRole = 2, delayFraction = 0.02f),
    BurstParticleSpec(MaterialShapes.Diamond, angleDeg = 178f, distanceDp = 36.dp, sizeDp = 9.dp, spinDeg = 120f, colorRole = 0, delayFraction = 0.03f)
)

private fun RoundedPolygon.toCenteredComposePath(): Path {
    val androidPath = android.graphics.Path()
    toPath(path = androidPath)
    val bounds = RectF()
    androidPath.computeBounds(bounds, true)
    val maxDim = max(bounds.width(), bounds.height()).coerceAtLeast(1e-4f)
    val matrix = Matrix().apply {
        postTranslate(-bounds.centerX(), -bounds.centerY())
        postScale(1f / maxDim, 1f / maxDim)
    }
    androidPath.transform(matrix)
    return androidPath.asComposePath()
}

@Composable
fun DoneShapeBurst(
    triggerCount: Int,
    modifier: Modifier = Modifier
) {
    val travelProgress = remember { Animatable(0f) }
    val burstAlpha = remember { Animatable(0f) }
    val motionScheme = MaterialTheme.motionScheme
    val spatialSpec = motionScheme.slowSpatialSpec<Float>()
    val fadeSpec = motionScheme.slowEffectsSpec<Float>()

    val particlePaths = remember {
        DoneBurstSpecs.map { it.shape.toCenteredComposePath() }
    }
    val haloPath = remember { MaterialShapes.SoftBurst.toCenteredComposePath() }

    LaunchedEffect(triggerCount) {
        if (triggerCount <= 0) return@LaunchedEffect
        travelProgress.snapTo(0f)
        burstAlpha.snapTo(1f)
        launch { travelProgress.animateTo(1f, animationSpec = spatialSpec) }
        launch { burstAlpha.animateTo(0f, animationSpec = fadeSpec) }
    }

    val colorScheme = MaterialTheme.colorScheme
    val colors = remember(colorScheme) {
        listOf(
            colorScheme.tertiary,
            colorScheme.primary,
            colorScheme.secondary
        )
    }
    val haloColor = colorScheme.tertiary

    Canvas(modifier = modifier) {
        val alphaMaster = burstAlpha.value.coerceIn(0f, 1f)
        if (triggerCount <= 0 || alphaMaster <= 0.005f) return@Canvas
        val travel = travelProgress.value

        val originX = size.width / 2f
        val originY = size.height / 2f

        val haloScale = 16.dp.toPx() + 34.dp.toPx() * travel.coerceAtLeast(0f)
        val haloAlpha = (alphaMaster * 0.45f).coerceIn(0f, 1f)
        if (haloAlpha > 0.01f) {
            withTransform({
                translate(left = originX, top = originY)
                rotate(degrees = travel * 28f, pivot = Offset.Zero)
                scale(scaleX = haloScale, scaleY = haloScale, pivot = Offset.Zero)
            }) {
                drawPath(
                    path = haloPath,
                    color = haloColor,
                    alpha = haloAlpha,
                    style = Stroke(
                        width = (1.8.dp.toPx() / haloScale.coerceAtLeast(1f)).coerceAtLeast(0.01f)
                    )
                )
            }
        }

        DoneBurstSpecs.forEachIndexed { index, spec ->
            val localT = ((travel - spec.delayFraction) / (1f - spec.delayFraction))
                .coerceAtLeast(0f)
            if (localT <= 0.005f) return@forEachIndexed

            val rad = spec.angleDeg * (PI.toFloat() / 180f)
            val distPx = spec.distanceDp.toPx() * localT
            val px = originX + cos(rad) * distPx
            val py = originY + sin(rad) * distPx

            val popEnvelope = if (localT < 0.25f) {
                (localT / 0.25f) * 1.15f
            } else {
                1.15f - ((localT - 0.25f) * 0.45f).coerceIn(0f, 0.45f)
            }
            val sizePx = spec.sizeDp.toPx() * popEnvelope
            val particleAlpha = (alphaMaster * 0.95f).coerceIn(0f, 1f)

            if (sizePx > 0.5f && particleAlpha > 0.01f) {
                withTransform({
                    translate(left = px, top = py)
                    rotate(degrees = spec.spinDeg * localT, pivot = Offset.Zero)
                    scale(scaleX = sizePx, scaleY = sizePx, pivot = Offset.Zero)
                }) {
                    drawPath(
                        path = particlePaths[index],
                        color = colors[spec.colorRole],
                        alpha = particleAlpha
                    )
                }
            }
        }
    }
}
