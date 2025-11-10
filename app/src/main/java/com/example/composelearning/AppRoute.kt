package com.example.composelearning

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.navigation.Route
import kotlinx.parcelize.Parcelize

sealed class AppRoute(
    @param:StringRes val title: Int
): Route {

    @Parcelize
    data object AddItem : AppRoute(R.string.add_item)

    sealed class Tab(
        val image: ImageVector,
        title: Int
    ) : AppRoute(title) {
        @Parcelize data object Items : Tab(Icons.AutoMirrored.Filled.List, R.string.items)
        @Parcelize data object Settings : Tab(Icons.Default.Settings , R.string.settings,)
        @Parcelize data object Profile : Tab(Icons.Default.Person, R.string.profile)
    }
}