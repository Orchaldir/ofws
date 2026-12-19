package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.Fixed
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.GurpsSkill
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.Undefined
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.entries
import at.orchaldir.ofws.ui.model.utils.math.DEFAULT_INT_RANGE
import at.orchaldir.ofws.ui.model.utils.math.EditRangeInt
import at.orchaldir.ofws.ui.model.utils.math.displayRangeInt
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.utils.doNothing

// show

@Composable
fun DisplayStatisticLimit(
    limit: StatisticLimit,
    showUndefined: Boolean = true,
) {
    val text = when (limit) {
        is AbsoluteStatisticLimit -> displayRangeInt(limit.range) + " (Absolute)"
        is RelativeStatisticLimit -> displayRangeInt(limit.range) + " (Relative)"
        UndefinedStatisticLimit -> if (showUndefined) {
            "Undefined"
        } else {
            ""
        }

        UnmodifiableStatistic -> "Unmodifiable"
    }

    Text(text)
}

// edit

@Composable
fun EditStatisticLimit(
    limit: StatisticLimit,
    label: String = "Limit",
    onChange: (StatisticLimit) -> Unit,
) {
    var type by remember { mutableStateOf(limit.getType()) }
    var range by remember {
        val value = when (limit) {
            is AbsoluteStatisticLimit -> limit.range
            is RelativeStatisticLimit -> limit.range
            else -> DEFAULT_INT_RANGE
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            StatisticLimitType.Absolute -> AbsoluteStatisticLimit(range)
            StatisticLimitType.Relative -> RelativeStatisticLimit(range)
            StatisticLimitType.Undefined -> UndefinedStatisticLimit
            StatisticLimitType.Unmodifiable -> UnmodifiableStatistic
        }

        onChange(data)
    }

    ShowDetails(label) {
        SelectValue(StatisticLimitType.entries, type) {
            type = it
            update()
        }

        when (type) {
            StatisticLimitType.Absolute -> EditRangeInt(range) {
                range = it
                update()
            }
            StatisticLimitType.Relative -> EditRangeInt(range) {
                range = it
                update()
            }
            StatisticLimitType.Undefined -> doNothing()
            StatisticLimitType.Unmodifiable -> doNothing()
        }
    }
}

