package com.example.recetandroid.database.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.launch
import com.example.recetandroid.database.repositories.MealRepository

class RandomMealViewModel (private val repo: MealRepository) : ViewModel() {

}