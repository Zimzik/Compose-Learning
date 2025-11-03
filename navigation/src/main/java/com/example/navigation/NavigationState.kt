package com.example.navigation

import androidx.compose.runtime.Stable

/**
 * State of navigation. We van define current route and if we are on the root route.
 */

@Stable
interface NavigationState {
    val isRoot: Boolean
    val currentRoute: Route
}