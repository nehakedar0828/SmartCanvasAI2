package com.example.smartcanvasai.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path


data class DrawPath(
    val path : Path,
    val color : Color,
    val stroke: Float,
    val isEraser: Boolean
)