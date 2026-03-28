package com.ankur.mylatestproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.ankur.mylatestproject.components.practice.MyNavigation

import com.ankur.mylatestproject.ui.theme.MyMaterialTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyMaterialTheme() {
                Scaffold() {paddingValues ->
                    MyNavigation(Modifier.padding(paddingValues))
                }
            }
        }
    }
}

