package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun SimpleTooltip(
    tooltip: String?,
    content: @Composable (enabled: Boolean) -> Unit,
) {
    if (tooltip != null) {
        TooltipBox(
            positionProvider = TooltipDefaults
                .rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = {
                PlainTooltip { Text(tooltip) }
            },
            state = rememberTooltipState()
        ) {
            content(true)
        }
    } else {
        content(false)
    }
}


@Composable
fun ComplexTooltip(
    title: String,
    showTooltip: Boolean = true,
    tooltip: @Composable () -> Unit,
    content: @Composable (enabled: Boolean) -> Unit,
) {
    if (showTooltip) {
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
            content(true)
        }
    } else {
        content(false)
    }
}
