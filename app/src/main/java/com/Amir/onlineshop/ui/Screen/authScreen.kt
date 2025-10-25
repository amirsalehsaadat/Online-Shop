package com.Amir.onlineshop.ui.Screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PHONE
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Amir.onlineshop.R
import com.Amir.onlineshop.ui.theme.button
import com.Amir.onlineshop.ui.theme.circle
import com.Amir.onlineshop.ui.theme.core


@Composable
fun authScreen() {
    Box(modifier = Modifier.fillMaxSize())
    {
        Column(
            Modifier
                .fillMaxSize()
                .background(color = core), verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Spacer(modifier = Modifier.height(170.dp))
            Image(
                painter = painterResource(R.drawable.logo),
                "",
                modifier = Modifier.size(height = 84.dp, width = 101.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(R.drawable.online),
                "",
                modifier = Modifier.size(height = 38.dp, width = 198.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(colors = ButtonDefaults.buttonColors(Color.Transparent),
                modifier = Modifier.background(
                    shape = RoundedCornerShape(10.dp),
                    brush = button
                ),
                onClick = {}
            ) {
                Text("ثبت نام", fontSize = 26.sp
                , fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(15.dp))

            Button(colors = ButtonDefaults.buttonColors(Color.Transparent),
                modifier = Modifier.background(
                    shape = RoundedCornerShape(10.dp),
                    brush = button
                ).padding(horizontal = 10.dp),
                onClick = {}
            ) {
                Text("ورود", fontSize = 26.sp
                    , fontWeight = FontWeight.Bold)
            }
        }

       mainCanvas()
    }
}