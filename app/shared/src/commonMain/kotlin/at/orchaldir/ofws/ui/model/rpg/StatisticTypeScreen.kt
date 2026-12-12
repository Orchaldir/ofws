package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowInt
import at.orchaldir.ofws.ui.utils.ShowName
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

@Composable
fun StatisticTypeScreen(
    state: GuiState,
    onDetails: (StatisticTypeId) -> Unit,
    onEdit: (StatisticTypeId) -> Unit,
) {
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }

    LaunchedEffect(Unit) {
        state.update(STATISTIC, STATISTIC_TYPE)
        statistics = state.elements().getStatisticStorage().getList()
    }

    ElementScreen(
        state,
        state.clients.statisticType,
        onDetails,
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it) },
            TableColumn("Statistics") {
                ShowInt(statistics.count { statistic -> statistic.type == it.id })
            },
        )
    }
}