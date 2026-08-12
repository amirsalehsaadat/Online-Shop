package com.Amir.onlineshop.ui.Screen.profileScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.Amir.onlineshop.ui.Screen.ButtonNavigationBar
import com.Amir.onlineshop.ui.Screen.topAppBar
import com.Amir.onlineshop.ui.theme.button
import com.Amir.onlineshop.ui.theme.core
import com.Amir.onlineshop.ui.theme.iranSans

@Composable
fun profileEdit(navController: NavController) {
    Scaffold(
        topBar = { topAppBar({ navController.popBackStack()}, {}) },
        bottomBar = { ButtonNavigationBar(0, { 0 }) })
    { paddingValues ->
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Column(
                modifier = Modifier
                    .background(core)
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 15.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                var name by remember { mutableStateOf("") }
                var number by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var date by remember { mutableStateOf("") }
                bigBoxProfile({}, {})

                FieldLabel("نام و نام خانوادگی:", 16.sp)

                customTextField(name) { name = it }

                Spacer(Modifier.height(20.dp))

                FieldLabel("شماره همراه:", 16.sp)

                customTextField(number) { number = it }

                Spacer(Modifier.height(20.dp))

                FieldLabel("ایمیل:", 16.sp)

                customTextField(email) { email = it }

                Spacer(Modifier.height(20.dp))

                FieldLabel("تاریخ تولد:", 16.sp)

                BirthDateField(date) { date = it }

                Spacer(Modifier.height(20.dp))

                FieldLabel("جنسیت:", 16.sp)

                GenderSelector()

                Spacer(Modifier.height(30.dp))

                SubmitButton("ثبت تغییرات") {}


            }
        }
    }
}

@Composable
fun FieldLabel(text: String, size: TextUnit) {
    Text(
        text, fontSize = size, fontWeight = FontWeight.Bold, fontFamily = iranSans,
        color = Color.Black, modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun customTextField(value: String, onValue: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValue,
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White),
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
}

@Composable
private fun BirthDateField(value: String, onValue: (String) -> Unit) {
    TextField(
        value = value, onValueChange = onValue , modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(color = Color.White),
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
        trailingIcon = {
            Icon(
                Icons.Default.EditCalendar, "",
                tint = Color.Gray
            )
        }

    )
}

@Composable
private fun GenderSelector() {
    var gender by remember { mutableStateOf("مرد") }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(30.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically)
        {
            RadioButton(
                selected = gender == "زن",
                onClick = { gender = "زن" },
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFDE4515))
            )
            Text("زن")
        }
        Row(verticalAlignment = Alignment.CenterVertically)
        {
            RadioButton(
                selected = gender == "مرد",
                onClick = { gender = "مرد" },
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFDE4515))
            )
            Text("مرد")
        }
    }
}

@Composable
fun SubmitButton(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(brush = button)
            .clickable { onClick }, contentAlignment = Alignment.Center
    )
    {
        Text(
            text, fontSize = 14.sp, fontFamily = iranSans,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
