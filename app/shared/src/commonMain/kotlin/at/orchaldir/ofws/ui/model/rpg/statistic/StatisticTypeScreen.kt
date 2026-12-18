package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.nameColumn
import at.orchaldir.ofws.ui.utils.ShowInt
import com.mamon.tablekmp.model.TableColumn

@Composable
fun StatisticTypeScreen(
    state: GuiState,
) {
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }

    LaunchedEffect(Unit) {
        statistics = state.elements().getStatisticStorage().getList()
    }

    ElementScreen(
        state,
        state.clients.statisticType,
    ) {
        listOf(
            nameColumn(),
            TableColumn("Statistics") {
                ShowInt(statistics.count { statistic -> statistic.type == it.id })
            },
        )
    }
}