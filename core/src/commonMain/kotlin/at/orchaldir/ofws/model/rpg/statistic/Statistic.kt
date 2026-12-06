package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.createIdentifier
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val STATISTIC_TYPE = "Statistic"

@JvmInline
@Serializable
value class StatisticId(val identifier: String) : Id {

    constructor(origin: String, index: Int): this(createIdentifier(origin, index))

    override fun type() = STATISTIC_TYPE
    override fun identifier() = identifier
}

@Serializable
data class Statistic(
    val id: StatisticId,
    val name: Name = Name.init(id),
    val data: StatisticData = Attribute(),
) : Element<StatisticId> {

    override fun id() = id
    override fun name() = name

    override fun canDelete(state: State) = DeleteResult(id)
        .addElements(state.getStatisticsBasedOn(id))

    override fun validate(state: State) = validate(state, listOf(id))

    fun validate(state: State, usedIds: List<StatisticId>) {
        data.baseValue().validate(state, usedIds)
    }

}