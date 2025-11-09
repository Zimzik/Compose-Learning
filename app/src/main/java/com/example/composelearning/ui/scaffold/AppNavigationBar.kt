package com.example.composelearning.ui.scaffold

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearning.AppRoute
import com.example.composelearning.R
import com.example.composelearning.rootTabs
import com.example.navigation.NavigationState
import com.example.navigation.Router

@Composable
fun AppNavigationBar(
    navigationState: NavigationState,
    router: Router
) {
    AppNavigationContent(
        isRootRoute = navigationState.isRoot,
        currentRoute = (navigationState.currentRoute as? AppRoute.Tab) ?: AppRoute.Tab.Items,
        onRestart = { tab ->
            router.restart(tab)
        }
    )
}

@Composable
fun AppNavigationContent(
    isRootRoute: Boolean,
    currentRoute: AppRoute.Tab,
    onRestart: (AppRoute.Tab) -> Unit
) {
    if (isRootRoute) {
        NavigationBar {
            rootTabs.forEach { tab ->
                NavigationBarItem(
                    selected = currentRoute == tab,
                    label = {
                        Text(stringResource(tab.title))
                    },
                    icon = {
                        Icon(imageVector = tab.image, contentDescription = stringResource(R.string.navigation_menu_icon))
                    },
                    onClick = {
                        onRestart(tab)
                    }
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun AppNavigationBarWithItems() {
    AppNavigationContent(
        isRootRoute = true,
        currentRoute = AppRoute.Tab.Items,
        onRestart = {}
    )
}

@Composable
@Preview(showBackground = true)
fun AppNavigationBarWithSettings() {
    AppNavigationContent(
        isRootRoute = true,
        currentRoute = AppRoute.Tab.Settings,
        onRestart = {}
    )
}

@Composable
@Preview(showBackground = true)
fun AppNavigationBarWithProfile() {
    AppNavigationContent(
        isRootRoute = true,
        currentRoute = AppRoute.Tab.Profile,
        onRestart = {}
    )
}