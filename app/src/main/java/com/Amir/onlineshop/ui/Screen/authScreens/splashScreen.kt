package com.Amir.onlineshop.ui.Screen.authScreens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.Amir.onlineshop.R
import com.Amir.onlineshop.navigation.Screens
import com.Amir.onlineshop.ui.theme.button
import com.Amir.onlineshop.ui.theme.core
import com.Amir.onlineshop.viewModel.LoginViewModel
import kotlinx.coroutines.delay


@Composable
fun splashScreen(
    navController: NavController, viewModel: LoginViewModel = hiltViewModel()
) {
    Box(modifier = Modifier.fillMaxSize())
    {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = core),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Image(
                painter = painterResource(R.drawable.logo),
                "",
                modifier = Modifier.size(height = 132.dp, width = 159.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(R.drawable.online),
                "",
                modifier = Modifier.size(height = 38.dp, width = 198.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))

            GradientCircularProgressIndicator()
        }

        mainCanvas()
        LaunchedEffect(Unit) {
            viewModel.splashDelay()
            if (viewModel.isLoggedIn.value)
                navController.navigate(Screens.Main.route) {
                    popUpTo(Screens.Splash.route) { inclusive = true }
                }
            else
                navController.navigate(Screens.Auth.route)
        }
    }

}

@Composable
private fun GradientCircularProgressIndicator(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 4.dp,
    gradient: Brush = button
) {
    // انیمیشن زاویه چرخش
    val infiniteTransition = rememberInfiniteTransition()
    val rotate by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(1000, easing = LinearEasing),
            RepeatMode.Restart
        )
    )

    Canvas(
        modifier = modifier
            .size(40.dp)
            .rotate(rotate)
    ) {
        drawArc(
            brush = gradient,
            startAngle = 0f,
            sweepAngle = 270f, // دایره ناقص برای افکت اسپین
            useCenter = false,
            style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
        )
    }
}
