package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.FieldElementLinks
import io.ktor.client.*

@Composable
fun StatisticTypeDetails(
    state: GuiState,
    type: StatisticType,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onStatisticDetails: (Statistic) -> Unit,
) {
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }
    var current by remember { mutableStateOf(type) }

    LaunchedEffect(Unit) {
        statistics = state.elements().getStatisticStorage().getList()
    }

    ElementDetails(
        state,
        state.clients.statisticType,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {
        FieldElementLinks(
            "Statistics",
            statistics.filter { it.type == current.id },
            onStatisticDetails,
        )
    }
}