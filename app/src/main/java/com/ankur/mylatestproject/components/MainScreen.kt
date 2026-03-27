package com.ankur.mylatestproject.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.ankur.mylatestproject.components.bottombar.MyNavigationBar
import com.ankur.mylatestproject.components.carasoule.CarouselExample_MultiBrowse
import com.ankur.mylatestproject.components.nav3.RootNavigation
import com.ankur.mylatestproject.components.topbar.SmallTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        modifier = modifier,
        topBar = {
            SmallTopBar(scrollBehavior) {

            }
        }, bottomBar = {
            MyNavigationBar()
        }
    ) {paddingValues ->
        Column(modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
            .padding(paddingValues)) {
            RootNavigation()
        }
    }
}