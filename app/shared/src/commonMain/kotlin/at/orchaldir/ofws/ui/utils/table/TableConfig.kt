package at.orchaldir.ofws.ui.utils.table

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class TableConfigNew(
    val rowHeight: Dp = 60.dp,
    val headerHeight: Dp = 60.dp,
    val headerBackground: Color = Color.LightGray,
    val borderColor: Color = Color.Black,
    val borderWidth: Dp = 1.dp,
    val paddingFront: Dp = 15.dp,
)
