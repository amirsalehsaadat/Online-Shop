package com.Amir.onlineshop.ui.Screen.authScreens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.Amir.onlineshop.R
import com.Amir.onlineshop.navigation.Screens
import com.Amir.onlineshop.ui.theme.button
import com.Amir.onlineshop.ui.theme.core
import com.Amir.onlineshop.ui.theme.iranSans
import com.Amir.onlineshop.viewModel.LoginViewModel


@Composable
fun loginScreen(
    viewModel: LoginViewModel = hiltViewModel(), navController: NavController
) {
    Box(modifier = Modifier.fillMaxSize())
    {
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        val context = LocalContext.current
        val login by viewModel.stateLogin.collectAsState()
        val message = viewModel.loginMessage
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

            Row {
                Text(
                    "آنلاین شاپ", fontSize = 20.sp,
                    fontFamily = iranSans,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xffEF472C)
                )
                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    "فروشگاه اینترنتی ", fontSize = 20.sp,
                    fontFamily = iranSans,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xff333333)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                ": نام کاربری ", fontSize = 20.sp,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth(),
                fontFamily = iranSans,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xff333333),
                textAlign = TextAlign.Right,

                )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = {
                    Text(
                        "نام کاربری خود را وارد کنید:",
                        textAlign = TextAlign.Right,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.LightGray,
                        fontSize = 16.sp,
                        fontWeight = FontWeight(700)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 23.dp, start = 23.dp),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.LightGray,
                    errorIndicatorColor = Color.Red,
                    errorContainerColor = Color.White,
                    errorSupportingTextColor = Color.Red,
                )

            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                ": رمز عبور", fontSize = 20.sp,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth(),
                fontFamily = iranSans,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xff333333),
                textAlign = TextAlign.Right,

                )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = {
                    Text(
                        "رمز خود را وارد کنید :",
                        textAlign = TextAlign.Right,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.LightGray,
                        fontSize = 16.sp,
                        fontWeight = FontWeight(700)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 23.dp, start = 23.dp),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.LightGray,
                    errorIndicatorColor = Color.Red,
                    errorContainerColor = Color.White,
                    errorSupportingTextColor = Color.Red,
                ),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                    modifier = Modifier
                        .background(
                            shape = RoundedCornerShape(10.dp),
                            brush = button
                        )
                        .padding(horizontal = 10.dp),
                    onClick = { viewModel.login(email, password) }
                ) {
                    Text(
                        "ورود", fontSize = 20.sp, fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                    modifier = Modifier.background(
                        shape = RoundedCornerShape(10.dp),
                        brush = button
                    ),
                    onClick = { navController.popBackStack() }
                ) {
                    Text(
                        "بازگشت", fontSize = 20.sp, fontWeight = FontWeight.Bold
                    )
                }
            }


        }

        mainCanvas()

        LaunchedEffect(Unit) {
            message.collect {
                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        if (login) {
            navController.navigate(Screens.Main.route)
            {
                popUpTo(Screens.Splash.route) {
                    inclusive = true
                }
            }
            viewModel.onLoginSuccess()

        }


    }
}