package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun StatisticTypeEditor(
    state: GuiState,
    id: StatisticTypeId,
    onBack: () -> Unit,
) {
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        type = state.elements().getStatisticTypeStorage().getOrThrow(id)
    }

    ElementEditor(
        state,
        state.clients.statisticType,
        type,
        { name ->
            StatisticType(
                    type.id,
                    name,
                )
        },
        { onBack() },
        onBack,
    )
}