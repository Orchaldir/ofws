package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Brackets(
    showBrackets: Boolean = true,
    content: @Composable () -> Unit,
) = if (showBrackets) {
    Text("(")
    content()
    Text(")")
} else {
    content()
}