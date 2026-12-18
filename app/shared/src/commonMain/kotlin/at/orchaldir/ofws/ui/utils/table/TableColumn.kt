package at.orchaldir.ofws.ui.utils.table

import androidx.compose.runtime.Composable

data class TableColumnNew<T>(
    val name: String,
    val weight: Float = 1f,
    val content: @Composable (item: T) -> Unit,
)
