package com.example.bmimvvm.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewmodel: ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    private val height: Float
        get() = heightInput.toFloatOrNull() ?: 0f
    private val heightInMeters: Float
        get() = height / 100
    private val weight: Float
        get() = weightInput.toFloatOrNull() ?: 0f
    val bmi: Float
        get() {
            return if (height >0 && weight >0) {
                weight / (heightInMeters * heightInMeters)
            } else 0f
        }
}