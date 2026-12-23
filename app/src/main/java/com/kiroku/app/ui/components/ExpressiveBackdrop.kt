package com.kiroku.app.ui.components

import android.graphics.RuntimeShader
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.toArgb
import org.intellij.lang.annotations.Language

@Language("AGSL")
private const val AMBIENT_MONET_SHADER = """
uniform float2 iResolution;
uniform float iTime;
layout(color) uniform half4 iSurface;
layout(color) uniform half4 iTertiary;
layout(color) uniform half4 iSecondary;

half4 main(float2 fragCoord) {
    float2 uv = fragCoord / max(iResolution, float2(1.0));
    float2 p1 = float2(0.24 + 0.14 * sin(iTime * 0.38), 0.22 + 0.10 * cos(iTime * 0.32));
    float2 p2 = float2(0.76 + 0.12 * cos(iTime * 0.28), 0.74 + 0.12 * sin(iTime * 0.42));

    float d1 = smoothstep(0.88, 0.0, distance(uv, p1));
    float d2 = smoothstep(0.92, 0.0, distance(uv, p2));

    half4 col = mix(iSurface, iTertiary, half(d1 * 0.15));
    col = mix(col, iSecondary, half(d2 * 0.11));
    return col;
}
"""

@Composable
fun ExpressiveBackdrop(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme
    val shader = remember { RuntimeShader(AMBIENT_MONET_SHADER) }

    val transition = rememberInfiniteTransition(label = "backdrop_breath")
    val time by transition.animateFloat(
        initialValue = 0f,
        targetValue = 62.8318f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 48_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shader_time"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        shader.setFloatUniform("iResolution", size.width, size.height)
        shader.setFloatUniform("iTime", time)
        shader.setColorUniform("iSurface", colorScheme.surface.toArgb())
        shader.setColorUniform("iTertiary", colorScheme.tertiaryContainer.toArgb())
        shader.setColorUniform("iSecondary", colorScheme.secondaryContainer.toArgb())

        drawRect(brush = ShaderBrush(shader))
    }
}
