package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.Lookup
import at.orchaldir.ofws.model.utils.LookupEntry
import at.orchaldir.ofws.model.utils.quantity.Quantity
import at.orchaldir.ofws.utils.detectDependencyCircle
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

val ONLY_NUMBERS = StatisticBasedValueType.entries - StatisticBasedValueType.FixedQuantity

enum class StatisticBasedValueType {
    Division,
    FixedNumber,
    FixedQuantity,
    Lookup,
    Product,
    Statistic,
    Sum,
}

@Serializable
sealed class StatisticBasedValue {

    fun getType() = when (this) {
        is DivisionOfValues -> StatisticBasedValueType.Division
        is FixedNumber -> StatisticBasedValueType.FixedNumber
        is FixedQuantity -> StatisticBasedValueType.FixedQuantity
        is NumberLookup -> StatisticBasedValueType.Lookup
        is ProductOfValues -> StatisticBasedValueType.Product
        is StatisticLookup -> StatisticBasedValueType.Statistic
        is SumOfValues -> StatisticBasedValueType.Sum
    }

    fun isBasedOn(other: StatisticId): Boolean = when (this) {
        is DivisionOfValues -> dividend.isBasedOn(other) || divisor.isBasedOn(other)
        is FixedNumber -> false
        is FixedQuantity -> false
        is NumberLookup -> statistic == other
        is ProductOfValues -> values.any { it.isBasedOn(other) }
        is StatisticLookup -> statistic == other
        is SumOfValues -> values.any { it.isBasedOn(other) }
    }

    fun processStatistics(process: (StatisticId) -> Unit): Unit = when (this) {
        is DivisionOfValues -> {
            dividend.processStatistics(process)
            divisor.processStatistics(process)
        }

        is FixedNumber -> doNothing()
        is FixedQuantity -> doNothing()
        is NumberLookup -> process(statistic)
        is ProductOfValues -> values.forEach { it.processStatistics(process) }
        is StatisticLookup -> process(statistic)
        is SumOfValues -> values.forEach { it.processStatistics(process) }
    }

    fun validate(state: ServerState, usedIds: List<StatisticId>): Unit = when (this) {
        is DivisionOfValues -> {
            dividend.validate(state, usedIds)
            divisor.validate(state, usedIds)
        }

        is FixedNumber -> doNothing()
        is FixedQuantity -> doNothing()
        is NumberLookup -> validateStatistic(state, statistic, usedIds)
        is ProductOfValues -> validateListOfValues("Product", state, values, usedIds)
        is StatisticLookup -> validateStatistic(state, statistic, usedIds)
        is SumOfValues -> validateListOfValues("Sum", state, values, usedIds)
    }

    private fun validateStatistic(
        state: ServerState,
        id: StatisticId,
        usedIds: List<StatisticId>,
    ) = detectDependencyCircle<StatisticId, Statistic>(state, id, usedIds) { next, nextUsedIds ->
        next.validate(state, nextUsedIds)
    }
}

private fun validateListOfValues(
    text: String,
    state: ServerState,
    values: List<StatisticBasedValue>,
    usedIds: List<StatisticId>,
) {
    require(values.size >= 2) { "$text requires at least 2 entries!" }
    values.forEach { it.validate(state, usedIds) }
}

@Serializable
@SerialName("Division")
data class DivisionOfValues(
    val dividend: StatisticBasedValue,
    val divisor: StatisticBasedValue,
) : StatisticBasedValue()

@Serializable
@SerialName("Fixed")
data class FixedNumber(
    val number: Int,
) : StatisticBasedValue()

@Serializable
@SerialName("Quantity")
data class FixedQuantity(
    val quantity: Quantity,
) : StatisticBasedValue()

@Serializable
@SerialName("Lookup")
data class NumberLookup(
    val statistic: StatisticId,
    val lookup: Lookup<Int> = Lookup(10, LookupEntry(100, 8)),
) : StatisticBasedValue()

@Serializable
@SerialName("Product")
data class ProductOfValues(
    val values: List<StatisticBasedValue>,
) : StatisticBasedValue()

@Serializable
@SerialName("Statistic")
data class StatisticLookup(
    val statistic: StatisticId,
) : StatisticBasedValue()

@Serializable
@SerialName("Sum")
data class SumOfValues(
    val values: List<StatisticBasedValue>,
) : StatisticBasedValue()