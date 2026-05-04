package com.straintempexplorer.core.ui.util

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

val smoothTween300 = tween<Float>(durationMillis = 300, easing = FastOutSlowInEasing)
val smoothTween600 = tween<Float>(durationMillis = 600, easing = FastOutSlowInEasing)
val springMedium   = spring<Float>(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
val springLow      = spring<Float>(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow)

val FuturisticEasing = CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f)
