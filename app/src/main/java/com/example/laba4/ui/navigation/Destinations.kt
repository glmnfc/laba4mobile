package com.example.laba4.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Store
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.laba4.R

sealed class BottomDestination(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    data object Home : BottomDestination("home", R.string.home_title, Icons.Default.Home)
    data object Categories : BottomDestination("categories", R.string.categories_title, Icons.Default.Store)
    data object Settings : BottomDestination("settings", R.string.settings_title, Icons.Default.Settings)
}

sealed class DrawerDestination(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    data object Home : DrawerDestination("home", R.string.home_title, Icons.Default.Home)
    data object Categories : DrawerDestination("categories", R.string.categories_title, Icons.Default.Store)
    data object About : DrawerDestination("about", R.string.about_title, Icons.Default.Info)
    data object Settings : DrawerDestination("settings", R.string.settings_title, Icons.Default.Settings)
}
