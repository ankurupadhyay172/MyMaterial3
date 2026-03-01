package com.ankur.mylatestproject.components

import android.util.Log
import androidx.lifecycle.ViewModel

class MyViewModel: ViewModel() {
    init {
        Log.d("MyViewModel1", "ViewModel is created")
    }

    override fun onCleared() {
        Log.d("MyViewModel1", "onCleared: is called")
    }
}