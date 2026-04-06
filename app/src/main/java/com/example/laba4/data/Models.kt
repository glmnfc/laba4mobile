package com.example.laba4.data

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

data class Recommendation(
    val id: String,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    val icon: ImageVector
)

data class Category(
    val id: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector,
    val places: List<Recommendation>
)
