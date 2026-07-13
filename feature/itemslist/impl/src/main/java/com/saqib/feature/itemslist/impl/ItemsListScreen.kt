package com.saqib.feature.itemslist.impl

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue


@Composable
fun ItemsListScreen(onItemClick: (name: String) -> Unit) {
    val listItems  by remember { mutableStateOf(listOf("string1", "string2")) }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(top = 50.dp).padding(PaddingValues(horizontal = 20.dp)),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(listItems) { item ->
            ItemView(
                name = item,
                onItemClick = onItemClick
            )
        }
    }
}

@Composable
private fun ItemView(
    name: String,
    onItemClick: (name: String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().clickable(enabled = true, onClick = { onItemClick(name) })
    ) {
        Text(
            text = name
        )
    }
}

@PreviewLightDark
@Composable
private fun PreviewItemsListScreen() {
    MaterialTheme {
        ItemsListScreen(onItemClick = {})
    }
}