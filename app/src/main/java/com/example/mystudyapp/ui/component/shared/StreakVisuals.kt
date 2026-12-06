package com.example.mystudyapp.ui.component.shared

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlin.math.cos
import kotlin.math.sin

data class StreakTierStyle(
    val tierTitle: String,
    val flameTopColor: Color,
    val flameBottomColor: Color,
    val flameCoreColor: Color,
    val ribbonColor: Color,
    val ribbonBorderColor: Color,
    val iconTint: Color,
    val cardBgColor: Color,
    val rayColor: Color
)

/**
 * Maps streak count to progressive flame colors:
 * - 0: Muted gray (lost/not started)
 * - 1..29: Fiery orange-red
 * - 30..99: Vibrant purple
 * - 100..199: Deep royal purple
 * - 200+: Intense dark violet
 */
fun getStreakTierStyle(streak: Int): StreakTierStyle {
    return when {
        streak <= 0 -> StreakTierStyle(
            tierTitle = "Chưa có chuỗi",
            flameTopColor = Color(0xFFCBD5E1),
            flameBottomColor = Color(0xFF94A3B8),
            flameCoreColor = Color(0xFFF1F5F9),
            ribbonColor = Color(0xFF64748B),
            ribbonBorderColor = Color(0xFF475569),
            iconTint = Color(0xFF94A3B8),
            cardBgColor = Color(0xFFF1F5F9),
            rayColor = Color(0xFFCBD5E1)
        )
        streak < 30 -> StreakTierStyle(
            tierTitle = "Ngọn lửa Rực cháy",
            flameTopColor = Color(0xFFFF9E00),
            flameBottomColor = Color(0xFFEF4444),
            flameCoreColor = Color(0xFFFEF08A),
            ribbonColor = Color(0xFFEA580C),
            ribbonBorderColor = Color(0xFFC2410C),
            iconTint = Color(0xFFEA580C),
            cardBgColor = Color(0xFFFFF7ED),
            rayColor = Color(0xFFFDBA74)
        )
        streak < 100 -> StreakTierStyle(
            tierTitle = "Ngọn lửa Tím (30+ ngày)",
            flameTopColor = Color(0xFFC084FC),
            flameBottomColor = Color(0xFF9333EA),
            flameCoreColor = Color(0xFFFAE8FF),
            ribbonColor = Color(0xFF9333EA),
            ribbonBorderColor = Color(0xFF7E22CE),
            iconTint = Color(0xFF9333EA),
            cardBgColor = Color(0xFFFAF5FF),
            rayColor = Color(0xFFD8B4FE)
        )
        streak < 200 -> StreakTierStyle(
            tierTitle = "Tím Huyền Thoại (100+ ngày)",
            flameTopColor = Color(0xFFA855F7),
            flameBottomColor = Color(0xFF6D28D9),
            flameCoreColor = Color(0xFFF3E8FF),
            ribbonColor = Color(0xFF6D28D9),
            ribbonBorderColor = Color(0xFF5B21B6),
            iconTint = Color(0xFF6D28D9),
            cardBgColor = Color(0xFFF3E8FF),
            rayColor = Color(0xFFC084FC)
        )
        else -> StreakTierStyle(
            tierTitle = "Tím Tối Thượng (200+ ngày)",
            flameTopColor = Color(0xFF7E22CE),
            flameBottomColor = Color(0xFF3B0764),
            flameCoreColor = Color(0xFFE9D5FF),
            ribbonColor = Color(0xFF4C1D95),
            ribbonBorderColor = Color(0xFF2E1065),
            iconTint = Color(0xFF4C1D95),
            cardBgColor = Color(0xFFEDE9FE),
            rayColor = Color(0xFFA855F7)
        )
    }
}

@Composable
fun StreakCelebrationDialog(
    streak: Int,
    wasResetAfterMiss: Boolean,
    onDismiss: () -> Unit
) {
    val tier = remember(streak) { getStreakTierStyle(streak) }
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val popScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.45f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "streak_pop_scale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "streak_glow")
    val rayRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ray_rotation"
    )
    val flamePulse by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flame_pulse"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                ),
            contentAlignment = Alignment.Center
        ) {
            // Animated Sunburst + Flame + Ribbon Number (no outer card frame)
            Box(
                modifier = Modifier
                    .size(260.dp)
                    .graphicsLayer {
                        scaleX = popScale
                        scaleY = popScale
                    },
                contentAlignment = Alignment.Center
            ) {
                // Sunburst rays
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationZ = rayRotation }
                ) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = size.minDimension / 2f
                    val rayCount = 12
                    for (i in 0 until rayCount) {
                        val startAngle = (i * (360f / rayCount)) * (Math.PI / 180.0)
                        val endAngle = startAngle + (14.0 * Math.PI / 180.0)
                        val path = Path().apply {
                            moveTo(center.x, center.y)
                            lineTo(
                                center.x + (radius * cos(startAngle)).toFloat(),
                                center.y + (radius * sin(startAngle)).toFloat()
                            )
                            lineTo(
                                center.x + (radius * cos(endAngle)).toFloat(),
                                center.y + (radius * sin(endAngle)).toFloat()
                            )
                            close()
                        }
                        drawPath(
                            path = path,
                            color = tier.rayColor.copy(alpha = 0.35f)
                        )
                    }
                }

                // Layered Flame Canvas
                Canvas(
                    modifier = Modifier
                        .size(180.dp)
                        .graphicsLayer {
                            scaleX = flamePulse
                            scaleY = flamePulse
                        }
                ) {
                    val w = size.width
                    val h = size.height

                    // Outer Flame Shape
                    val outerFlame = Path().apply {
                        moveTo(w * 0.50f, h * 0.04f)
                        cubicTo(w * 0.72f, h * 0.22f, w * 0.94f, h * 0.45f, w * 0.88f, h * 0.72f)
                        cubicTo(w * 0.83f, h * 0.90f, w * 0.68f, h * 0.96f, w * 0.50f, h * 0.96f)
                        cubicTo(w * 0.30f, h * 0.96f, w * 0.14f, h * 0.86f, w * 0.12f, h * 0.66f)
                        cubicTo(w * 0.10f, h * 0.44f, w * 0.26f, h * 0.28f, w * 0.36f, h * 0.20f)
                        cubicTo(w * 0.34f, h * 0.34f, w * 0.42f, h * 0.36f, w * 0.50f, h * 0.04f)
                        close()
                    }
                    drawPath(
                        path = outerFlame,
                        brush = Brush.verticalGradient(
                            colors = listOf(tier.flameTopColor, tier.flameBottomColor)
                        )
                    )

                    // Inner Glowing Core
                    val innerFlame = Path().apply {
                        moveTo(w * 0.50f, h * 0.44f)
                        cubicTo(w * 0.64f, h * 0.58f, w * 0.70f, h * 0.74f, w * 0.62f, h * 0.86f)
                        cubicTo(w * 0.57f, h * 0.92f, w * 0.43f, h * 0.92f, w * 0.38f, h * 0.86f)
                        cubicTo(w * 0.30f, h * 0.74f, w * 0.36f, h * 0.58f, w * 0.50f, h * 0.44f)
                        close()
                    }
                    drawPath(
                        path = innerFlame,
                        color = tier.flameCoreColor.copy(alpha = 0.88f)
                    )
                }

                // Ribbon Banner with Streak Count inside the flame
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = (-26).dp),
                    shape = RoundedCornerShape(16.dp),
                    color = tier.ribbonColor,
                    shadowElevation = 8.dp,
                    border = BorderStroke(2.5.dp, Color.White)
                ) {
                    Text(
                        text = "$streak",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 28.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
