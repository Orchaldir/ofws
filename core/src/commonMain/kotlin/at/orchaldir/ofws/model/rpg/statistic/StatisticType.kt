package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val STATISTIC_TYPE = "Statistic Type"

@JvmInline
@Serializable
value class StatisticTypeId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = STATISTIC_TYPE
    override fun identifier() = identifier
}

@Serializable
data class StatisticType(
    val id: StatisticTypeId,
    val name: Name = Name.init(id),
    val limit: StatisticLimit = UndefinedStatisticLimit,
) : Element<StatisticTypeId> {

    override fun id() = id
    override fun name() = name

    override fun getUsage(state: ElementState) = ElementUsage(id)
        .addElements(state.getStatisticsOfType(id))

    override fun validate(state: ServerState) = limit.validate()

}