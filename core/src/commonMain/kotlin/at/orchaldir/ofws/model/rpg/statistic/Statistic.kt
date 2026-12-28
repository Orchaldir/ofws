package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.UnitOfMeasurement
import at.orchaldir.ofws.model.utils.Unitless
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getCharacterTemplatesWith
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val STATISTIC = "Statistic"

@JvmInline
@Serializable
value class StatisticId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = STATISTIC
    override fun identifier() = identifier
}

@Serializable
data class Statistic(
    val id: StatisticId,
    val type: StatisticTypeId,
    val name: Name = Name.init(id),
    val base: StatisticBasedValue = FixedNumber(0),
    val cost: StatisticCost = UndefinedStatisticCost,
    val unit: UnitOfMeasurement = Unitless,
    val limit: StatisticLimit = UndefinedStatisticLimit,
) : Element<StatisticId> {

    override fun id() = id
    override fun name() = name

    fun getLimit(type: StatisticType) = if (limit is UndefinedStatisticLimit) {
        type.limit
    } else {
        limit
    }

    override fun getUsage(state: ElementState) = ElementUsage(id)
        .addElements(state.getCharacterTemplatesWith(id))
        .addElements(state.getStatisticsBasedOn(id))

    override fun validate(state: ServerState) = validate(state, listOf(id))

    fun validate(state: ServerState, usedIds: List<StatisticId>) {
        base.validate(state, usedIds)
        limit.validate()
    }

}