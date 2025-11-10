package com.example.composelearning.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearning.AppRoute
import com.example.composelearning.ItemRepository
import com.example.navigation.LocalRouter

@Composable
fun AddItemScreen() {
    val itemRepository = ItemRepository.get()
    val router = LocalRouter.current

    AddItemContent(
        onSubmitNewItem = { item ->
            itemRepository.addItem(item)
            router.pop()
        },
        onLaunchSettingsScreen = {
            router.launch(AppRoute.Tab.Settings)
        }
    )
}


@Composable
fun AddItemContent(
    onSubmitNewItem: (String) -> Unit,
    onLaunchSettingsScreen: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var newItemValue by rememberSaveable { mutableStateOf("") }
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
            onClick = { onSubmitNewItem(newItemValue) },
        ) {
            Text("Submit data")
        }
        Button(
            onClick = onLaunchSettingsScreen,
        ) {
            Text("Launch Settings")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun AddItemScreenPreview() {
    AddItemContent(onSubmitNewItem = {}, onLaunchSettingsScreen = {})
}