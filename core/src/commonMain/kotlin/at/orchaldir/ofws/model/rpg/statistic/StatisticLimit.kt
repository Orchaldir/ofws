package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class StatisticLimitType {
    Absolute,
    Relative,
    Undefined,
    Unmodifiable,
}

@Serializable
sealed class StatisticLimit {

    fun getType() = when (this) {
        is AbsoluteStatisticLimit -> StatisticLimitType.Absolute
        is RelativeStatisticLimit -> StatisticLimitType.Relative
        UndefinedStatisticLimit -> StatisticLimitType.Undefined
        UnmodifiableStatistic -> StatisticLimitType.Unmodifiable
    }

    fun getRelativeRange(base: Int, default: Int) = when (this) {
        is AbsoluteStatisticLimit -> range - base
        is RelativeStatisticLimit -> range
        UndefinedStatisticLimit -> RangeInt(-default, +default)
        UnmodifiableStatistic -> RangeInt(0, 0)
    }

    fun validate() = when (this) {
        is AbsoluteStatisticLimit -> range.validate("Statistic Limit")
        is RelativeStatisticLimit -> range.validate("Statistic Limit")
        UndefinedStatisticLimit -> doNothing()
        UnmodifiableStatistic -> doNothing()
    }
}

@Serializable
@SerialName("Absolute")
data class AbsoluteStatisticLimit(
    val range: RangeInt,
) : StatisticLimit()

@Serializable
@SerialName("Relative")
data class RelativeStatisticLimit(
    val range: RangeInt,
) : StatisticLimit()

@Serializable
@SerialName("Undefined")
data object UndefinedStatisticLimit : StatisticLimit()

@Serializable
@SerialName("Unchanging")
data object UnmodifiableStatistic : StatisticLimit()