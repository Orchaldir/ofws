package at.orchaldir.ofws.ui.utils.table

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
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
) {

    fun getCellModifier(isHeader: Boolean): Modifier {
        var modifier = Modifier
            .fillMaxSize()

        if (isHeader) {
            modifier = modifier.background(headerBackground)
        }

        return modifier
            .border(borderWidth, borderColor)
            .padding(start = paddingFront)
    }

}
