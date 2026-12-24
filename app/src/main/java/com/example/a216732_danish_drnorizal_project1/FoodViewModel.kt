package com.example.a216732_danish_drnorizal_project1

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

// VIEWMODEL: one instance holds the app's data and is shared by every screen
class FoodViewModel : ViewModel() {

    private var nextId = 5

    // The list of food items. When it changes, every screen that reads it redraws.
    val foods = mutableStateListOf(
        FoodItem(1, "Milk", "Fridge", "Eat soon"),
        FoodItem(2, "Frozen chicken", "Freezer", "Fresh"),
        FoodItem(3, "Bread", "Pantry", "Eat soon"),
        FoodItem(4, "Leftover nasi lemak", "Fridge", "Urgent")
    )

    // Used by the Add Food screen
    fun add(name: String, storage: String, priority: String) {
        foods.add(FoodItem(nextId++, name, storage, priority))
    }

    // Used by the Food Detail screen
    fun findById(id: Int): FoodItem? = foods.firstOrNull { it.id == id }

    fun markUsed(id: Int) {
        val index = foods.indexOfFirst { it.id == id }
        if (index >= 0) foods[index] = foods[index].copy(used = true)
    }

    fun updatePriority(id: Int, newPriority: String) {
        val index = foods.indexOfFirst { it.id == id }
        if (index >= 0) {
            foods[index] = foods[index].copy(priority = newPriority, used = false)
        }
    }

    fun remove(id: Int) {
        foods.removeAll { it.id == id }
    }
}

