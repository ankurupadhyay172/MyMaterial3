package com.ankur.mylatestproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.Modifier
import com.ankur.mylatestproject.components.nav3.RootNavigation
import com.ankur.mylatestproject.ui.theme.MyLatestProjectTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLatestProjectTheme {
                RootNavigation(Modifier.statusBarsPadding())
            }
        }
    }
}

