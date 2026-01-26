package com.ankur.mylatestproject.components.topbar

import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmallTopBar(scrollBehavior: TopAppBarScrollBehavior,onClick:()-> Unit) {
    TopAppBar(title = { Text("Hi, Ankur")},
        scrollBehavior = scrollBehavior,
        navigationIcon = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Menu,null)
            }
        },
        actions = {
            IconButton(onClick = {}) {
            Icon(Icons.Default.Settings,null)
            }
            IconButton(onClick = {}) {
            Icon(Icons.Default.Person,null)
            }
        }, modifier = Modifier.clickable(onClick = onClick))
}