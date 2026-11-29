package at.orchaldir.ofws.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.ui.rpg.EditStatisticData
import com.hyperether.resources.stringResource
import io.ktor.client.*
import kotlinx.coroutines.launch
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.edit_element

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementEditor(
    element: ELEMENT,
    onUpdate: (Name) -> Unit,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    var name by remember { mutableStateOf(element.name()) }

    SpacedColumn(
        Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        Text(stringResource(Res.string.edit_element, name.text), fontSize = 20.sp)

        SelectName(name) {
            name = it
        }

        content()

        SpacedRow {
            UpdateButton {
                onUpdate(name)
                onBack()
            }
            CancelButton(onClick = onBack)
        }
    }
}