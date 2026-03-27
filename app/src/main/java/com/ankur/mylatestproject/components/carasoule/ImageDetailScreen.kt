package com.ankur.mylatestproject.components.carasoule

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

@Composable
fun ImageDetailScreen(
    animatedContentScope: AnimatedContentScope,
    sharedTransitionScope: SharedTransitionScope,
    imageResId: Int
) {
    with(sharedTransitionScope){
    Box(
        contentAlignment = Alignment.Center
    ) {

            Image(painter = painterResource(imageResId),"",
                modifier = Modifier.sharedElement(
                    sharedContentState = rememberSharedContentState(key = imageResId),
                    animatedVisibilityScope = animatedContentScope,
                    boundsTransform = {_,_->
//                        tween(1000)
                        spring(
                            dampingRatio = 0.8f,
                            stiffness = 380f)
                    }
                ))
        }

    }

}