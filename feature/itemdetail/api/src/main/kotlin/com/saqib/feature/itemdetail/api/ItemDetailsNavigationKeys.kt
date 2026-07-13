package com.saqib.feature.itemdetail.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


@Serializable
data class ItemDetailKey(val name: String): NavKey