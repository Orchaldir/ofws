package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.utils.ElementState
import kotlinx.serialization.Serializable

@Serializable
data class Statblock(
    val statistics: Map<StatisticId, Int> = emptyMap(),
) {
    constructor(statistic: StatisticId, value: Int) : this(mapOf(statistic to value))

    fun applyTo(statblock: Statblock): Statblock {
        val newStatistics = statblock.statistics.toMutableMap()

        statistics.forEach { (id, modifier) ->
            newStatistics[id] = (newStatistics[id] ?: 0) + modifier
        }

        return Statblock(newStatistics)
    }

    fun resolve(state: ElementState, statistic: StatisticId) = resolve(
        state,
        state.getStatisticStorage().getOrThrow(statistic),
    )

    fun resolve(state: ElementState, statistic: Statistic): Int? {
        val base = resolveBase(state, statistic.base) ?: return null
        val offset = statistics[statistic.id] ?: 0

        return base + offset
    }

    fun resolveBase(state: ElementState, statistic: Statistic) =
        resolveBase(state, statistic.base)

    private fun resolveBase(
        state: ElementState,
        base: StatisticBasedValue,
    ): Int? = when (base) {
        is DivisionOfValues -> {
            val dividend = resolveBase(state, base.dividend)
            val divisor = resolveBase(state, base.divisor)

            if (dividend != null && divisor != null) {
                dividend / divisor
            } else {
                null
            }
        }

        is FixedQuantity -> error("Fixed Quantity is unsupported by Statblock!")
        is FixedNumber -> base.number
        is NumberLookup -> {
            val lookupIndex = resolve(state, base.statistic) ?: return null

            base.lookup.get(lookupIndex)
        }

        is ProductOfValues -> base.values
            .mapNotNull { resolveBase(state, it) }
            .reduceOrNull { product, value -> product * value }

        is StatisticLookup -> resolve(state, base.statistic) ?: return null
        is SumOfValues -> base.values
            .mapNotNull { resolveBase(state, it) }
            .reduceOrNull { sum, value -> sum + value }
    }

    fun validate(state: ServerState) {
        state.elements.getStatisticStorage().require(statistics.keys)

        statistics.forEach { (statisticId, value) ->
            validateStatistic(state, statisticId, value)
        }
    }

    private fun Statblock.validateStatistic(
        state: ServerState,
        statisticId: StatisticId,
        value: Int,
    ) {
        val statistic = state.elements.getStatisticStorage().getOrThrow(statisticId)
        val statisticType = state.elements.getStatisticTypeStorage().getOrThrow(statistic.type)
        val base = resolveBase(state.elements, statistic) ?: 0
        val limit = statistic.getLimit(statisticType)
        val range = limit.getRelativeRange(base, 100)

        range.validateValue(value, "value ($value) for ${statisticId.print()}")
    }
}
