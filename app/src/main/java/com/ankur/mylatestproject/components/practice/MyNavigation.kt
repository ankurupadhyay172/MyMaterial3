package com.ankur.mylatestproject.components.practice

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

@Composable
fun MyNavigation(modifier: Modifier = Modifier) {
    val backStack: SnapshotStateList<@JvmWildcard NavKey> =
        remember { mutableStateListOf(MyScreen.ListScreen) }
    SharedTransitionLayout() {
        AnimatedContent(backStack.last()) {
            NavDisplay(
                backStack = backStack,
                modifier = modifier,
                entryProvider = entryProvider {
                    entry<MyScreen.ListScreen> {
                        MyListScreen(
                            sharedTransitionScope = this@SharedTransitionLayout,
                            animatedVisibilityScope = this@AnimatedContent
                        ) { item ->
                            backStack.add(MyScreen.DetailScreen(item))
                        }
                    }
                    entry<MyScreen.DetailScreen> { item ->
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(painter = painterResource(item.id), "",
                                modifier = Modifier.sharedElement(
                                    sharedContentState = rememberSharedContentState("image/${item.id}"),
                                    this@AnimatedContent,
                                    boundsTransform = {_,_->
                                        spring(
                                            0.6f,
                                            380f
                                        )
                                    }
                                ))
                        }
                    }
                }
            )
        }
    }
}