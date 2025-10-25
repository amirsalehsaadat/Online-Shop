package com.Amir.onlineshop.ui.Screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import com.Amir.onlineshop.ui.theme.circle

@Composable
fun mainCanvas(){
    Canvas(modifier = Modifier.fillMaxSize())
    {
        drawCircle(
            color = circle,
            radius = 392f,
            center = Offset(970f, 50f)

        )

        drawCircle(
            color = circle,
            radius = 392f,
            center = Offset(90f, 2150f)
        )

        drawCircle(
            color = circle,
            radius = 130f,
            center = Offset(5f, 850f)

        )
    }
}