package com.example.composelearning.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composelearning.ItemRepository

@Composable
fun ItemsScreen() {
    val itemsRepository = ItemRepository.get()
    val items by itemsRepository.getItems().collectAsStateWithLifecycle()
    val isItemsListEmpty by remember { derivedStateOf { items.isEmpty() } }

    ItemsContent(
        isItemsEmpty = isItemsListEmpty,
        items = { items }
    )
}

@Composable
fun ItemsContent(
    isItemsEmpty: Boolean,
    items: () -> List<String>,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (isItemsEmpty) {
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
                items(items.invoke()) { item ->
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
@Preview(showBackground = true)
fun EmptyItemsScreenPreview() {
    ItemsContent(true) { emptyList() }
}

@Composable
@Preview(showBackground = true)
fun ItemsScreenPreview() {
    ItemsContent(false) {
        (0..10).map { index ->
            "Item #$index"
        }
    }
}