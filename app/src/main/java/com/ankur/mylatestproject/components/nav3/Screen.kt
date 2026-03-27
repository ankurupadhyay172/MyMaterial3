package com.ankur.mylatestproject.components.nav3

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Screen: NavKey {

    data object ListScreen: Screen
    @Serializable
    data class DetailScreen(val id: Int): Screen
    @Serializable
    data class ImageDetailScreen(val imageRes:Int): Screen

}