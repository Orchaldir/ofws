package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import kotlinx.serialization.Serializable

@Serializable
data class Statblock(
    val statistics: Map<StatisticId, Int> = emptyMap(),
) {
    constructor(statistic: StatisticId, value: Int) : this(mapOf(statistic to value))
}
