package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.ui.model.utils.math.displayRangeInt

// display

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

