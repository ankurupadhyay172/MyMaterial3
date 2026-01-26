package com.ankur.mylatestproject.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.ankur.mylatestproject.components.bottombar.BottomSheetTest
import com.ankur.mylatestproject.components.bottombar.DialogShapeTest
import com.ankur.mylatestproject.components.bottombar.MyNavigationBar
import com.ankur.mylatestproject.components.card.MyCard
import com.ankur.mylatestproject.components.topbar.SmallTopBar

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MyHomeScreen() {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    var bottomSheet  by remember { mutableStateOf(false) }
    Scaffold(topBar = {
        SmallTopBar(scrollBehavior){
        bottomSheet = true
        }
    },
        bottomBar = {
            MyNavigationBar()
        }) {paddingValues ->

        LazyColumn(modifier = Modifier.fillMaxSize().
        nestedScroll(scrollBehavior.nestedScrollConnection).padding(paddingValues)) {
            item {
                BottomSheetTest()
            }
            items(50){
                MyCard()
            }
        }
    }

}