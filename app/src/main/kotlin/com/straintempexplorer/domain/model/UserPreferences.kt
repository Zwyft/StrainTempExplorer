package com.straintempexplorer.domain.model

data class UserPreferences(
    val useCelsius: Boolean = false,
    val defaultTemp: Int = 375,
    val hapticFeedback: Boolean = true,
    val particleIntensity: Float = 1.0f
)
