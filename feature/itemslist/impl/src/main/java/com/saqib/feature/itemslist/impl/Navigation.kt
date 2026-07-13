package com.saqib.feature.itemslist.impl

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.saqib.feature.itemdetail.api.ItemDetailKey

import com.saqib.feature.itemslist.api.ItemsListKey

@Composable
fun EntryProviderScope<NavKey>.ItemListNavigation(
    backstack: NavBackStack<NavKey>
) {
    entry<ItemsListKey> {
        ItemsListScreen(
            onItemClick = { name ->
                backstack.add(ItemDetailKey(name))
            }
        )
    }
}