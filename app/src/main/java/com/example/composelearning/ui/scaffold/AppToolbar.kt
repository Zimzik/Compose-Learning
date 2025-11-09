package com.example.composelearning.ui.scaffold

import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearning.AppRoute
import com.example.composelearning.ItemRepository
import com.example.composelearning.R
import com.example.navigation.NavigationState
import com.example.navigation.Router

@Composable
fun AppToolbar(
    navigationState: NavigationState,
    router: Router
) {
    val itemsRepository = ItemRepository.get()
    AppToolbarContent(
        currentRoute = (navigationState.currentRoute as? AppRoute) ?: AppRoute.Tab.Items,
        isRootRoute = navigationState.isRoot,
        onPopNavigation = {
            router.pop()
        },
        onClearAction = {
            itemsRepository.clear()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppToolbarContent(
    currentRoute: AppRoute,
    isRootRoute: Boolean,
    onPopNavigation: () -> Unit,
    onClearAction: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Text(stringResource(currentRoute.title))
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary
        ),
        navigationIcon = {
            IconButton(onClick = {
                if (!isRootRoute) onPopNavigation()
            }) {
                Icon(
                    imageVector = if (isRootRoute) {
                        Icons.Default.Menu
                    } else {
                        Icons.AutoMirrored.Filled.ArrowBack
                    },
                    contentDescription = stringResource(R.string.back_button)
                )
            }
        },
        actions = {
            var showPopupMenu by remember { mutableStateOf(false) }
            val context = LocalContext.current

            IconButton(onClick = {
                showPopupMenu = true
            }) {
                Icon(Icons.Default.MoreVert, contentDescription = stringResource(R.string.toolbar_menu))
            }
            DropdownMenu(
                expanded = showPopupMenu,
                onDismissRequest = {
                    showPopupMenu = false
                }
            ) {
                DropdownMenuItem(
                    text = {
                        Text("About")
                    },
                    onClick = {
                        Toast.makeText(context, "Scaffold App", Toast.LENGTH_SHORT).show()
                        showPopupMenu = false
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text("Clear")
                    },
                    onClick = {
                        onClearAction()
                        showPopupMenu = false
                    }
                )
            }
        }
    )
}

@Composable
@Preview(showBackground = true)
fun AppToolbarPreviewItems() {
    AppToolbarContent(
        currentRoute = AppRoute.Tab.Items,
        isRootRoute = true,
        onPopNavigation = {},
        onClearAction = {}
    )
}

@Composable
@Preview(showBackground = true)
fun AppToolbarPreviewAddItem() {
    AppToolbarContent(
        currentRoute = AppRoute.AddItem,
        isRootRoute = false,
        onPopNavigation = {},
        onClearAction = {}
    )
}