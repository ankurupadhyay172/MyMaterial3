package com.ankur.mylatestproject.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.ankur.mylatestproject.components.bottombar.MyNavigationBar
import com.ankur.mylatestproject.components.topbar.SmallTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyHomeScreen() {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(topBar = {
        SmallTopBar(scrollBehavior)
    },
        bottomBar = {
            MyNavigationBar()
        }) {paddingValues ->
        LazyColumn(modifier = Modifier.fillMaxSize().
        nestedScroll(scrollBehavior.nestedScrollConnection).padding(paddingValues)) {
            item {
                Button(onClick = {}) {
                    Text("My Profile")
                }
            }
            items(50){
                Text("Sample Item $it",
                    modifier = Modifier.padding(16.dp))
            }
        }
    }

}