package com.ankur.mylatestproject.components.practice

import androidx.annotation.DrawableRes
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class MyScreen:NavKey {
    object ListScreen:MyScreen()
    @Serializable
    data class DetailScreen(@DrawableRes val id:Int) : MyScreen()
}