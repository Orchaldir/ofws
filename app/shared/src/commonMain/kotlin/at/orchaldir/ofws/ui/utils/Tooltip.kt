package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun ComplexTooltip(
    title: String,
    showTooltip: Boolean,
    tooltip: @Composable () -> Unit,
    content: @Composable (enabled: Boolean) -> Unit,
) {
    if (showTooltip) {
        content(true)
    } else {
        TooltipBox(
            positionProvider = TooltipDefaults
                .rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = {
                RichTooltip(
                    title = { Text(title) }
                ) {
                    tooltip()
                }
            },
            state = rememberTooltipState()
        ) {
            content(false)
        }
    }
}
