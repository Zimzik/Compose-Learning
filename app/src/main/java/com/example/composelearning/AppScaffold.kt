package com.example.composelearning

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearning.AppRoute.Tab.Items
import com.example.composelearning.AppRoute.Tab.Profile
import com.example.composelearning.AppRoute.Tab.Settings
import com.example.composelearning.ui.scaffold.AppFloatingActionButton
import com.example.composelearning.ui.scaffold.AppNavigationBar
import com.example.composelearning.ui.scaffold.AppToolbar
import com.example.composelearning.ui.screens.AddItemScreen
import com.example.composelearning.ui.screens.ItemsScreen
import com.example.composelearning.ui.screens.ProfileScreen
import com.example.composelearning.ui.screens.SettingsScreen
import com.example.navigation.NavigationHost
import com.example.navigation.rememberNavigation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold() {
    val navigation = rememberNavigation(Items)
    val (router, navigationState) = navigation

    Scaffold(
        topBar = { AppToolbar(navigationState, router) },
        floatingActionButton = { AppFloatingActionButton(navigationState, router) },
        floatingActionButtonPosition = FabPosition.End,
        bottomBar = { AppNavigationBar(navigationState, router) }
    ) { paddingValues ->
        NavigationHost(
            modifier = Modifier.padding(paddingValues),
            navigation = navigation
        ) { currentRoute ->
            when (currentRoute) {
                Items -> ItemsScreen()
                Settings -> SettingsScreen()
                Profile -> ProfileScreen()
                AppRoute.AddItem -> AddItemScreen()
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun ScaffoldPreview() {
    AppScaffold()
}