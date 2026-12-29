package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.model.utils.name.Name

@Composable
fun ShowDetails(
    name: Name,
    content: @Composable () -> Unit,
) = ShowDetails(
    name.text,
    content,
)

@Composable
fun ShowDetails(
    label: String?,
    content: @Composable () -> Unit,
) = Details(
    label,
    Alignment.Start,
    content,
)

@Composable
fun EditDetails(
    label: String?,
    content: @Composable () -> Unit,
) = Details(
    label,
    Alignment.CenterHorizontally,
    content,
)

@Composable
private fun Details(
    label: String?,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Black, RoundedCornerShape(20.dp))
    ) {
        SpacedColumn(Modifier.padding(20.dp), horizontalAlignment, 20.dp) {
            if (label != null) {
                Text(label, fontWeight = FontWeight.Bold)
            }

            content()
        }
    }
}