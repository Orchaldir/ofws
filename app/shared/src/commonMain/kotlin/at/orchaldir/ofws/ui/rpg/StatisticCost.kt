package at.orchaldir.ofws.ui.rpg

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.localize
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.*
import at.orchaldir.ofws.utils.SelectInt
import at.orchaldir.ofws.utils.SelectValue
import at.orchaldir.ofws.utils.ShowDetails
import com.hyperether.resources.pluralStringResource
import com.hyperether.resources.stringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.cost
import ofws.app.shared.generated.resources.cost_per_level

// display

@Composable
fun DisplayStatisticCost(
    cost: StatisticCost,
    showUndefined: Boolean = true,
) {
    val localization = cost.getType().localize()
    val text = when (cost) {
        is LinearStatisticCost -> "${cost.cost} ($localization)"
        GurpsSkillCost -> localization
        UndefinedStatisticCost -> if (showUndefined) {
            localization
        } else {
            return
        }
    }

    Text(text)
}

// edit

@Composable
fun EditStatisticCost(
    cost: StatisticCost,
    label: String = pluralStringResource(Res.plurals.cost, 1),
    onChange: (StatisticCost) -> Unit,
) {
    var type by remember { mutableStateOf(cost.getType()) }
    var cost by remember {
        val value = when (cost) {
            is LinearStatisticCost -> cost.cost
            else -> 1
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            GurpsSkill -> GurpsSkillCost
            Linear -> LinearStatisticCost(cost)
            Undefined -> UndefinedStatisticCost
        }

        onChange(data)
    }

    ShowDetails(label) {
        SelectValue(
            StatisticCostType.entries,
            type,
            { it.localize() },
        ) {
            type = it
            update()
        }

        if (type == Linear) {
            val label = stringResource(Res.string.cost_per_level)

            SelectInt(cost, label, 1, 10) {
                cost = it
                update()
            }
        }
    }
}
