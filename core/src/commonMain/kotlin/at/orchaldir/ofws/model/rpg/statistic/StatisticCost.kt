package at.orchaldir.ofws.model.rpg.statistic

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class StatisticCostType {
    GurpsSkill,
    Linear,
    Undefined,
}

@Serializable
sealed class StatisticCost {

    fun getType() = when (this) {
        GurpsSkillCost -> StatisticCostType.GurpsSkill
        is LinearStatisticCost -> StatisticCostType.Linear
        UndefinedStatisticCost -> StatisticCostType.Undefined
    }

    fun calculate(relativeLevel: Int) = when (this) {
        GurpsSkillCost -> if (relativeLevel <= 0) {
            0
        } else if (relativeLevel == 1) {
            1
        } else if (relativeLevel <= 2) {
            2
        } else {
            (relativeLevel - 2) * 4
        }

        is LinearStatisticCost -> relativeLevel * cost
        UndefinedStatisticCost -> 0
    }
}

@Serializable
@SerialName("GurpsSkill")
data object GurpsSkillCost : StatisticCost()

@Serializable
@SerialName("Linear")
data class LinearStatisticCost(
    val cost: Int,
) : StatisticCost()

@Serializable
@SerialName("Undefined")
data object UndefinedStatisticCost : StatisticCost()