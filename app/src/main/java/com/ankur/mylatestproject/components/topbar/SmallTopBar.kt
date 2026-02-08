package com.ankur.mylatestproject.components.topbar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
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

            IconButton(
                onClick = {},
                modifier = Modifier
                    .clip(MaterialShapes.Ghostish.toShape())
                    .background(MaterialTheme.colorScheme.primaryContainer)
            ) {
            Icon(Icons.Default.Person,null)
            }
        }, modifier = Modifier.clickable(onClick = onClick))
}