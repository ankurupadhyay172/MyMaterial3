package com.ankur.mylatestproject.components.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headset
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ShapePracticeHome() {
    var showSheet by remember { mutableStateOf(false) }
    Scaffold(topBar = {TopAppBar(title = {Text("Hi, Ankur")},
        actions = {
            IconButton(onClick = {},
                modifier = Modifier.clip(MaterialShapes.Ghostish.toShape())
                    .background(MaterialTheme.colorScheme.primaryContainer)) {
                Icon(Icons.Default.Person,"User")
            }
        }, modifier = Modifier.padding(12.dp))}){ innerPadding->

        LazyColumn(modifier = Modifier
            .padding(innerPadding)
            .padding(12.dp)) {
            item {
                AssistChip(onClick = {showSheet = true}, label = {Text("Filter")})
            }
            items(50){

                    OutlinedCard(modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)) {
                        Column(
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp)
                        ) {
                            Icon(Icons.Default.Headset,"Headphone",
                                modifier = Modifier.size(62.dp))
                            Text("Head Phone")
                        }

                    }

            }

        }
        if(showSheet){
            ModalBottomSheet({ showSheet = false }) {
                Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {

                    Text("My Filter")
                }
            }
        }
    }
}