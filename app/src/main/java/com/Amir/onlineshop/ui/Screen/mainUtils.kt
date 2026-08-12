package com.Amir.onlineshop.ui.Screen

import android.R.attr.x
import android.R.attr.y
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Amir.onlineshop.R
import com.Amir.onlineshop.ui.theme.mainOrange


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun topAppBar(
    onClickBack: () -> Unit, notificationClick: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    "",
                    modifier = Modifier.size(height = 37.dp, width = 56.dp)
                )

                Spacer(Modifier.width(2.dp))

                Image(
                    painter = painterResource(R.drawable.online), "",
                    modifier = Modifier.size(width = 75.dp, height = 18.dp)
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onClickBack)
            {
                Icon(
                    Icons.Default.ArrowBackIosNew, "",
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        actions = {
            Row(verticalAlignment = Alignment.CenterVertically)
            {
                Image( //profile Image
                    painter = painterResource(R.drawable.profile), "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(50))
                )

                Spacer(Modifier.width(12.dp))

                Box {
                    IconButton(onClick = notificationClick) {
                        Icon(Icons.Outlined.Notifications, "")
                    }

                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(Color.Red, shape = CircleShape)
                            .align(Alignment.TopEnd)
                            .offset(x = (-4).dp, y = 6.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                IconButton(onClick = { menuExpanded = !menuExpanded})
                {
                    Icon(if (menuExpanded) Icons.Default.Close
                        else Icons.Default.Menu, "")
                }
                Box {
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded=false },
                        offset = DpOffset(x = 0.dp,y = 56.dp),
                        modifier = Modifier
                            .background(color = Color.White)
                            .size(height = 468.dp, width = 360.dp)
                            .align(alignment = Alignment.TopEnd)
                    )
                    {
                        MenuItem("پروفایل کاربری", R.drawable.icon_user) {
                            menuExpanded = false
                        }

                        MenuItem("سفارشات من", R.drawable.order) {
                            menuExpanded = false
                        }

                        MenuItem("پشتیبانی", R.drawable.support) {
                            menuExpanded = false
                        }

                        MenuItem("قوانین و مقررات", R.drawable.rules) {
                            menuExpanded = false
                        }

                        MenuItem("درباره ما", R.drawable.about) {
                            menuExpanded = false
                        }

                        MenuItem("ارتباط با ما", R.drawable.contact) {
                            menuExpanded = false
                        }
                    }
                }

            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
            navigationIconContentColor = Color.Black,
            titleContentColor = Color.Black,
            actionIconContentColor = Color.Black
        )
    )
}

@Composable
fun MenuItem(title: String, icon: Int, onClick: () -> Unit) {
    DropdownMenuItem(
        text = {
            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            )
            {
                Text(title, textAlign = TextAlign.Right, modifier = Modifier.weight(1f))
                Spacer(Modifier.width(8.dp))
                Icon(
                    painter = painterResource(icon), title, modifier = Modifier.size(20.dp)
                )
            }
        },
        onClick = onClick
    )
}

@Composable
fun ButtonNavigationBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {

    val item = listOf(
        NavItem("پروفایل من", R.drawable.icon_user),
        NavItem("سبد خرید", R.drawable.icon_shopping),
        NavItem("دسته بندی", R.drawable.icon_category),
        NavItem("خانه", R.drawable.icon_home)
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    )
    {
        item.forEachIndexed { index, value ->
            val selected = index == selectedIndex

            NavigationBarItem(
                selected = selected,
                onClick = { onItemSelected(index) },
                icon = {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    )
                    {
                        Icon(
                            painter = painterResource(value.icon), value.label,
                            tint = if (selected) mainOrange else Color(0xFF444444),
                            modifier = Modifier.size(26.dp)
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            value.label, fontSize = 12.sp,
                            color = if (selected) mainOrange else Color(0xFF444444),
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                        )

                        if (selected)
                            Box(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .width(30.dp)
                                    .height(3.dp)
                                    .background(mainOrange)
                            )


                    }
                },
                alwaysShowLabel = false
            )
        }
    }
}

data class NavItem(val label: String, val icon: Int)