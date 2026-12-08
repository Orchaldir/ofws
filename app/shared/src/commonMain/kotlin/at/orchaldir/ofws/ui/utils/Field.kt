package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Field(
    label: String,
    content: @Composable () -> Unit,
) = SpacedRow {
    Text("$label:")
    content()
}
