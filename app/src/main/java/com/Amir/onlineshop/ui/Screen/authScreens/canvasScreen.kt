package com.Amir.onlineshop.ui.Screen.authScreens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.center
import com.Amir.onlineshop.ui.theme.circle

@Composable
fun mainCanvas(){
    Canvas(modifier = Modifier.fillMaxSize())
    {
        val width = size.width
        val height = size.height

        drawCircle(
            color = circle,
            radius = width*0.30f,
            center = Offset(width * 0.9f, height * 0.05f)

        )

        drawCircle(
            color = circle,
            radius = width*0.30f,
            center = Offset(width * 0.1f, height * 0.95f)
        )

        drawCircle(
            color = circle,
            radius = width * 0.16f,
            center = Offset(width * 0.05f, height * 0.3f)

        )
    }
}