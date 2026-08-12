package com.Amir.onlineshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.Amir.onlineshop.navigation.setupNavigation
import com.Amir.onlineshop.ui.Screen.ButtonNavigationBar
import com.Amir.onlineshop.ui.Screen.profileScreen.profileEdit
import com.Amir.onlineshop.ui.Screen.profileScreen.profileMain
import com.Amir.onlineshop.ui.Screen.topAppBar
import com.Amir.onlineshop.ui.theme.OnlineShopTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnlineShopTheme {
                setupNavigation()
            }
        }
    }
}

