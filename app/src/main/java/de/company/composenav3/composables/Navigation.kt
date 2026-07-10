package de.company.composenav3.composables

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
data object ItemKey: NavKey

@Serializable
data class ItemDetailKey(val name: String): NavKey

@Composable
fun MainNavigation() {

    val backstack = rememberNavBackStack(ItemKey)

    NavDisplay(
        backStack = backstack,
        onBack = { backstack.removeLastOrNull() },
        entryProvider = entryProvider {
            ItemListNavigation(backstack)
            ItemDetailNavigation()
        }
    )

}

@Composable
private fun EntryProviderScope<NavKey>.ItemDetailNavigation() {
    entry<ItemDetailKey> { key ->
        ItemDetailScreen(itemName = key.name)
    }
}

@Composable
private fun EntryProviderScope<NavKey>.ItemListNavigation(
    backstack: NavBackStack<NavKey>
) {
    entry<ItemKey> {
        ItemsListScreen(
            onItemClick = { name ->
                backstack.add(ItemDetailKey(name))
            }
        )
    }
}