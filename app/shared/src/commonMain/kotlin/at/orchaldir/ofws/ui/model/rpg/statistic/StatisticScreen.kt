package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.nameColumn
import com.mamon.tablekmp.model.TableColumn


@Composable
fun StatisticScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.statistic,
    ) {
        listOf(
            nameColumn(),
            TableColumn("Type") {
                ElementLink(state, it.type, state.navigator::showDetails)
            },
            TableColumn("Cost") { DisplayStatisticCost(it.cost, false) },
            TableColumn("Base Value") { DisplayStatisticBasedValue(state, it.base) },
            TableColumn("Unit") { DisplayUnitOfMeasurement(it.unit, false) },
        )
    }
}