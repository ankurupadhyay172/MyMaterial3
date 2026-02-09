package com.ankur.mylatestproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ankur.mylatestproject.components.HomeScreen
import com.ankur.mylatestproject.components.MyHomeScreen
import com.ankur.mylatestproject.components.practice.ShapePracticeHome
import com.ankur.mylatestproject.ui.theme.MyLatestProjectTheme
import com.ankur.mylatestproject.ui.theme.MyMaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLatestProjectTheme {
                ShapePracticeHome()
            }
        }
    }
}

