package de.company.composenav3.composables

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.saqib.feature.itemdetail.impl.ItemDetailNavigation
import com.saqib.feature.itemslist.api.ItemsListKey
import com.saqib.feature.itemslist.impl.ItemListNavigation

@Composable
fun MainNavigation() {

    val backstack = rememberNavBackStack(ItemsListKey)

    NavDisplay(
        backStack = backstack,
        onBack = { backstack.removeLastOrNull() },
        entryProvider = entryProvider {
            ItemListNavigation(backstack)
            ItemDetailNavigation()
        }
    )
}