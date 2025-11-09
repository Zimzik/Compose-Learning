package com.example.composelearning

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

interface ItemRepository {

    fun getItems(): StateFlow<List<String>>

    fun addItem(item: String)

    fun clear()

    companion object {
        fun get(): ItemRepository = ItemRepositoryImpl
    }
}

internal object ItemRepositoryImpl : ItemRepository {

    private val items = MutableStateFlow(generateFakeItems())

    override fun getItems(): StateFlow<List<String>> = items

    override fun addItem(item: String) {
        items.update { it + item}
    }

    override fun clear() {
        items.update { emptyList() }
    }

    private fun generateFakeItems() = List(10) { index ->
        "Item #$index"
    }
}