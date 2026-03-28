package com.ankur.mylatestproject.components.practice

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ankur.mylatestproject.R

@Composable
fun MyListScreen(modifier: Modifier = Modifier,
                 sharedTransitionScope: SharedTransitionScope,
                 animatedVisibilityScope: AnimatedVisibilityScope,
                 onClick:(Int)->Unit) {

    val list = mutableListOf(R.drawable.donut,R.drawable.eclair,
        R.drawable.cupcake,R.drawable.gingerbread,R.drawable.froyo)
    with(sharedTransitionScope) {
        LazyColumn() {
            items(list) { item ->
                Image(
                    painterResource(item), "",
                    modifier = Modifier.clickable {
                        onClick(item)
                    }.sharedElement(
                        sharedContentState = rememberSharedContentState("image/$item"),
                        animatedVisibilityScope,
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
}