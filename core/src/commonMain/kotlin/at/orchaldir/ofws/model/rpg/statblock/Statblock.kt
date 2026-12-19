package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.DivisionOfValues
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.model.rpg.statistic.ProductOfValues
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValue
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.SumOfValues
import at.orchaldir.ofws.utils.ElementState
import kotlinx.serialization.Serializable

@Serializable
data class Statblock(
    val statistics: Map<StatisticId, Int> = emptyMap(),
) {
    constructor(statistic: StatisticId, value: Int) : this(mapOf(statistic to value))

    fun resolve(state: ElementState, statistic: StatisticId) = resolve(
        state,
        state.getStatisticStorage().getOrThrow(statistic),
    )

    fun resolve(state: ElementState, statistic: Statistic): Int? {
        val base = resolve(state, statistic.base) ?: return null
        val offset = statistics[statistic.id] ?: 0

        return base + offset
    }

    private fun resolve(
        state: ElementState,
        base: StatisticBasedValue,
    ): Int? = when (base) {
        is DivisionOfValues -> {
            val dividend = resolve(state, base.dividend)
            val divisor = resolve(state, base.divisor)

            if (dividend != null && divisor != null) {
                dividend / divisor
            } else {
                null
            }
        }
        is FixedNumber -> base.default
        is ProductOfValues -> base.values
            .mapNotNull { resolve(state, it) }
            .reduceOrNull { product, value -> product * value }
        is StatisticLookup -> resolve(state, base.statistic) ?: return null
        is SumOfValues -> base.values
            .mapNotNull { resolve(state, it) }
            .reduceOrNull { sum, value -> sum + value }
    }

    fun validate(state: ServerState) {
        state.elements.getStatisticStorage().require(statistics.keys)
    }
}
