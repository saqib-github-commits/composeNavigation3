package com.saqib.feature.itemdetail.impl

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.saqib.feature.itemdetail.api.ItemDetailKey

@Composable
fun EntryProviderScope<NavKey>.ItemDetailNavigation() {
    entry<ItemDetailKey> { key ->
        ItemDetailScreen(itemName = key.name)
    }
}
