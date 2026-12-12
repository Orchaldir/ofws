package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.Field
import io.ktor.client.*

@Composable
fun StatisticDetails(
    state: GuiState,
    statistic: Statistic,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onTypeDetails: (StatisticType) -> Unit,
) {
    var current by remember { mutableStateOf(statistic) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }

    LaunchedEffect(statistic.id) {
        state.update(STATISTIC, STATISTIC_TYPE)
        types = state.elements().getStatisticTypeStorage().getList()
    }

    ElementDetails(
        state,
        state.clients.statistic,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {
        Field("Type") {
            ElementLink(types, statistic.type, onTypeDetails)
        }
        Field("Base Value") {
            DisplayStatisticBasedValue(state, statistic.base)
        }
        Field("Cost") {
            DisplayStatisticCost(statistic.cost)
        }
        Field("Cost") {
            DisplayUnitOfMeasurement(statistic.unit)
        }
    }
}