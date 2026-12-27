package com.moodnote.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.moodnote.app.model.EmotionTheme
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun MoodBackground(
    theme: EmotionTheme,
    noteId: String,
    modifier: Modifier = Modifier
) {
    val bg1 by animateColorAsState(theme.bg1, animationSpec = tween(700), label = "bg1")
    val bg2 by animateColorAsState(theme.bg2, animationSpec = tween(700), label = "bg2")
    val bg3 by animateColorAsState(theme.bg3, animationSpec = tween(700), label = "bg3")
    val glow1 by animateColorAsState(theme.glow1, animationSpec = tween(700), label = "glow1")
    val glow2 by animateColorAsState(theme.glow2, animationSpec = tween(700), label = "glow2")
    val accent by animateColorAsState(theme.accent, animationSpec = tween(700), label = "accent")

    val infinite = rememberInfiniteTransition(label = "motif")
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(5200, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulse"
    )
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "drift"
    )

    // Deterministic unique seed per note so every single note looks distinct
    val seed = abs(noteId.hashCode())
    val ox1 = 0.14f + (seed % 32) / 100f
    val oy1 = 0.12f + ((seed shr 3) % 30) / 100f
    val ox2 = 0.58f + ((seed shr 5) % 32) / 100f
    val oy2 = 0.58f + ((seed shr 7) % 30) / 100f

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.linearGradient(colors = listOf(bg1, bg2, bg3)))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft radial ambient orbs
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(glow1, Color.Transparent),
                    center = Offset(w * ox1, h * oy1 + pulse * 18f),
                    radius = w * 0.72f
                ),
                center = Offset(w * ox1, h * oy1 + pulse * 18f),
                radius = w * 0.72f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(glow2, Color.Transparent),
                    center = Offset(w * ox2, h * oy2 - pulse * 16f),
                    radius = w * 0.65f
                ),
                center = Offset(w * ox2, h * oy2 - pulse * 16f),
                radius = w * 0.65f
            )

            // Emotion-specific subtle ambient art
            val motifColor = accent.copy(alpha = if (theme.isDark) 0.14f else 0.12f)
            val stroke = Stroke(width = 2.2f, cap = StrokeCap.Round)

            when (theme.id) {
                "joy" -> {
                    val c = Offset(w * 0.80f, h * 0.20f)
                    listOf(90f, 160f, 240f, 340f).forEachIndexed { idx, r ->
                        drawCircle(
                            color = motifColor,
                            radius = r + pulse * (10f + idx * 4f),
                            center = c,
                            style = stroke
                        )
                    }
                }
                "calm" -> {
                    for (row in 0..4) {
                        val baseY = h * (0.30f + row * 0.13f)
                        val path = Path()
                        path.moveTo(0f, baseY)
                        var x = 0f
                        while (x <= w) {
                            val y = baseY + sin((x / w) * 6.28f + pulse * 2.1f + row) * 20f
                            path.lineTo(x, y)
                            x += 24f
                        }
                        drawPath(path, color = motifColor, style = stroke)
                    }
                }
                "sad" -> {
                    for (i in 0..14) {
                        val startX = ((i * 89 + seed) % 100) / 100f * w
                        val startY = (((i * 67) % 100) / 100f + drift) % 1.1f * h - 60f
                        drawLine(
                            color = motifColor,
                            start = Offset(startX, startY),
                            end = Offset(startX - 18f, startY + 76f),
                            strokeWidth = 2f,
                            cap = StrokeCap.Round
                        )
                    }
                }
                "anxious" -> {
                    val c = Offset(w * 0.5f, h * 0.44f)
                    listOf(110f, 185f, 270f, 360f).forEachIndexed { idx, r ->
                        drawCircle(
                            color = motifColor,
                            radius = r + pulse * (22f - idx * 2f),
                            center = c,
                            style = stroke
                        )
                    }
                }
                "inspired" -> {
                    for (i in 0..3) {
                        val xOff = w * (0.05f + i * 0.24f)
                        drawLine(
                            color = motifColor,
                            start = Offset(xOff, h),
                            end = Offset(xOff + w * 0.55f, 0f),
                            strokeWidth = 2f
                        )
                    }
                }
                "angry" -> {
                    val p1 = Path().apply {
                        moveTo(0f, h * 0.78f)
                        lineTo(w * 0.22f, h * 0.64f)
                        lineTo(w * 0.48f, h * 0.75f)
                        lineTo(w * 0.76f, h * 0.58f)
                        lineTo(w, h * 0.72f)
                    }
                    drawPath(p1, color = motifColor, style = stroke)
                }
                "overwhelmed" -> {
                    for (i in 0..4) {
                        val y = h * (0.28f + i * 0.13f)
                        val pad = w * (0.08f + i * 0.04f)
                        drawLine(
                            color = motifColor,
                            start = Offset(pad, y),
                            end = Offset(w - pad, y),
                            strokeWidth = 2f,
                            cap = StrokeCap.Round
                        )
                    }
                }
                "grateful" -> {
                    val c = Offset(w * 0.76f, h * 0.46f)
                    listOf(85f, 145f, 215f).forEach { r ->
                        drawCircle(color = motifColor, radius = r + pulse * 10f, center = c, style = stroke)
                    }
                    drawCircle(color = motifColor, radius = 90f, center = Offset(w * 0.22f, h * 0.28f), style = stroke)
                }
                else -> {
                    drawCircle(color = motifColor, radius = 160f + pulse * 10f, center = Offset(w * 0.8f, h * 0.24f), style = stroke)
                    drawCircle(color = motifColor, radius = 130f, center = Offset(w * 0.2f, h * 0.76f), style = stroke)
                }
            }
        }
    }
}
