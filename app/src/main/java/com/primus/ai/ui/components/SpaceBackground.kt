package com.primus.ai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.isActive
import kotlin.math.sin
import kotlin.random.Random

private const val TWO_PI = 6.2831853f

private data class Star(
    val x: Float,
    val y: Float,
    val radius: Float,
    val baseAlpha: Float,
    val speed: Float,
    val twinklePhase: Float
)

@Composable
fun SpaceBackground(
    modifier: Modifier = Modifier,
    starCount: Int = 120,
    content: @Composable BoxScope.() -> Unit = {}
) {
    val stars = remember(starCount) {
        List(starCount) {
            Star(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                radius = Random.nextFloat() * 1.2f + 0.4f,
                baseAlpha = Random.nextFloat() * 0.4f + 0.2f,
                speed = Random.nextFloat() * 0.015f + 0.004f,
                twinklePhase = Random.nextFloat() * TWO_PI
            )
        }
    }

    var time by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        while (isActive) {
            withFrameNanos { frameTime ->
                time = frameTime / 1_000_000_000f
            }
        }
    }

    Box(
        modifier = modifier.background(
            Brush.radialGradient(
                colors = listOf(
                    Color(0xFF0A0F1E),
                    Color(0xFF050810),
                    Color(0xFF010204)
                ),
                radius = Float.POSITIVE_INFINITY
            )
        )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val t = time
            stars.forEach { star ->
                val y = ((star.y + t * star.speed) % 1f)
                val twinkle = 0.7f + 0.3f * sin((t * 2f) + star.twinklePhase)
                drawCircle(
                    color = Color.White.copy(alpha = star.baseAlpha * twinkle),
                    radius = star.radius,
                    center = Offset(star.x * size.width, y * size.height)
                )
            }
        }
        content()
    }
}
