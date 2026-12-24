package com.example.a216732_danish_drnorizal_project1

import androidx.annotation.DrawableRes

data class FoodItem(
    val id: Int,
    val name: String,
    val storage: String,
    val priority: String,
    val used: Boolean = false
)

@DrawableRes
fun iconForStorage(storage: String): Int = when (storage) {
    "Freezer" -> R.drawable.freeze
    "Fridge" -> R.drawable.fridge
    else -> R.drawable.inventory
}

fun statusOf(item: FoodItem): String {
    return if (item.used) "Used" else item.priority
}