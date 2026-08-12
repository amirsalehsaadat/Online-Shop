package com.Amir.onlineshop.ui.Screen.profileScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.Amir.onlineshop.R
import com.Amir.onlineshop.ui.Screen.ButtonNavigationBar
import com.Amir.onlineshop.ui.Screen.topAppBar
import com.Amir.onlineshop.ui.theme.core
import com.Amir.onlineshop.ui.theme.iranSans

@Composable
fun profileMain(navController: NavController) {
    val item =
        listOf(
            ProfileOption("تجربه های خرید من ", R.drawable.dislike),
            ProfileOption("سفارشات من ", R.drawable.shopping_cart),
            ProfileOption("اعلانات من", R.drawable.notification),
            ProfileOption("تغییر رمز عبور ", R.drawable.password_code),
            ProfileOption("آدرس های من ", R.drawable.location),
            ProfileOption("علاقه مندی های من", R.drawable.bookmark)
        )
    Scaffold(
        topBar = { topAppBar({ navController.popBackStack()}, {}) },
        bottomBar = { ButtonNavigationBar(0, { 0 }) }
    ) { padding ->
        Column(modifier = Modifier.background(core)
            .fillMaxSize()
            .padding(padding)
        ) {
            bigBoxProfile({}, {})
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(8.dp)
                    .background(color = core),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            )
            {

                items(item) { ProfileOptionCard(it) }
            }


        }
    }
}

@Composable
private fun ProfileOptionCard(item: ProfileOption) {
    Box(
        modifier = Modifier
            .size(143.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable {}
            .border(
                width = 1.dp,
                color = Color(0xFFEDEDED),
                shape = RoundedCornerShape(16.dp)
            ), contentAlignment = Alignment.Center
    )
    {
        Column(
            modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Image(
                painter = painterResource(item.iconRes), item.title,
                modifier = Modifier.size(64.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                item.title, fontFamily = iranSans, color = Color(0xFF333333),
                fontWeight = FontWeight.Medium, textAlign = TextAlign.Center,
                fontSize = 14.sp
            )
        }

    }
}

data class ProfileOption(val title: String, val iconRes: Int)