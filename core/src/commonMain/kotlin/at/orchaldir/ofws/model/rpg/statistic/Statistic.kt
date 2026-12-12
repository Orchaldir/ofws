package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.UnitOfMeasurement
import at.orchaldir.ofws.model.utils.Unitless
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.createIdentifier
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val STATISTIC_TYPE = "Statistic"

@JvmInline
@Serializable
value class StatisticId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = STATISTIC_TYPE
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
) : Element<StatisticId> {

    override fun id() = id
    override fun name() = name

    override fun canDelete(state: ElementState) = DeleteResult(id)
        .addElements(state.getStatisticsBasedOn(id))

    override fun validate(state: ServerState) = validate(state, listOf(id))

    fun validate(state: ServerState, usedIds: List<StatisticId>) {
        base.validate(state, usedIds)
    }

}