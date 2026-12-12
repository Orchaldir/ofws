package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.FieldElementLinks

@Composable
fun StatisticTypeDetails(
    state: GuiState,
    old: StatisticType,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onStatisticDetails: (Statistic) -> Unit,
) {
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(old.id)) }

    LaunchedEffect(old.id) {
        state.update(STATISTIC, STATISTIC_TYPE)

        statistics = state.elements().getStatisticStorage().getList()
        type = state.elements().getStatisticTypeStorage().getOrThrow(old.id)
    }

    ElementDetails(
        state,
        state.clients.statisticType,
        type,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {
        FieldElementLinks(
            "Statistics",
            statistics.filter { it.type == old.id },
            onStatisticDetails,
        )
    }
}