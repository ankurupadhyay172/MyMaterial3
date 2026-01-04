package com.ankur.mylatestproject.components.bottombar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun MyNavigationBar() {
    val icons = listOf(Icons.Default.Home,
        Icons.Default.Favorite,
        Icons.Default.Call)

    val items = listOf("Home","Favorites","Calls")
    var selected by remember { mutableStateOf(0) }
    NavigationBar() {
       items.forEachIndexed { index, item ->
       NavigationBarItem(selected = selected==index, onClick = {selected = index},
           icon = { Icon(icons[index],item) },
           label = { Text(item) })
    }
    }
}