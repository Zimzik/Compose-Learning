package com.example.navigation

import androidx.compose.runtime.Stable

/**
 * Class which responsible for doing some actions with navigation state.
 */

@Stable
interface Router {

    fun launch(route: Route)

    fun pop()

    fun restart(route: Route)
}