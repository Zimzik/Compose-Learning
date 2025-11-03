package com.example.composelearning

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composelearning.AppRoute.Tab.Items
import com.example.composelearning.AppRoute.Tab.Profile
import com.example.composelearning.AppRoute.Tab.Settings
import com.example.composelearning.ui.theme.ComposeLearningTheme
import com.example.navigation.NavigationHost
import com.example.navigation.rememberNavigation

val rootTabs = listOf(Items, Settings, Profile)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLearningTheme {
                AppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(itemRepository: ItemRepository = ItemRepository.get()) {
    val items by itemRepository.getItems().collectAsStateWithLifecycle()

    val navigation = rememberNavigation(Items)
    val (router, navigationState) = navigation

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(stringResource((navigationState.currentRoute as? AppRoute)?.title ?: R.string.app_name))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        if (!navigationState.isRoot) router.pop()
                    }) {
                        Icon(
                            imageVector = if (navigationState.isRoot) {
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
                                itemRepository.clear()
                                showPopupMenu = false
                            }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            if (navigationState.currentRoute == Items) {
                FloatingActionButton(
                    onClick = {
                        router.launch(AppRoute.AddItem)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(R.string.add_action_button_icon)
                    )
                }
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        bottomBar = {
            if (navigationState.isRoot) {
                NavigationBar {
                    rootTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = navigationState.currentRoute == tab,
                            label = {
                                Text(stringResource(tab.title))
                            },
                            icon = {
                                Icon(imageVector = tab.image, contentDescription = stringResource(R.string.navigation_menu_icon))
                            },
                            onClick = {
                                router.restart(tab)
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavigationHost(
            modifier = Modifier.padding(paddingValues),
            navigation = navigation
        ) { currentRoute ->
            when (currentRoute) {
                Items -> ItemsScreen(items)
                Settings -> SettingsScreen()
                Profile -> ProfileScreen()
                AppRoute.AddItem -> AddItemScreen(onSubmitNewItem = { item ->
                    itemRepository.addItem(item)
                    router.pop()
                })
            }
        }
    }
}

@Composable
fun AddItemScreen(onSubmitNewItem: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var newItemValue by remember { mutableStateOf("") }
        val isAddEnabled by remember { derivedStateOf { newItemValue.isNotEmpty() } }
        OutlinedTextField(
            value = newItemValue,
            onValueChange = { newText ->
                newItemValue = newText
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            enabled = isAddEnabled,
            onClick = {
                onSubmitNewItem(newItemValue)
            },
        ) {
            Text("Submit data")
        }
    }
}

@Composable
fun ItemsScreen(items: List<String>) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (items.isEmpty()) {
            Text(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentHeight(),
                textAlign = TextAlign.Center,
                text = "List is empty"
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(items) { item ->
                    Text(
                        modifier = Modifier.padding(8.dp),
                        text = item,
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Settings screen")
    }
}

@Composable
fun ProfileScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Profile screen")
    }
}

@Composable
@Preview(showSystemUi = true)
fun MainAppScreenPreview() {
    ComposeLearningTheme {
        AppScreen()
    }
}