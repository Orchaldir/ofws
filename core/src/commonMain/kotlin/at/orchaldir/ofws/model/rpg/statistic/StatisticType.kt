package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.createIdentifier
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val STATISTIC_TYPE_TYPE = "StatisticType"

@JvmInline
@Serializable
value class StatisticTypeId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = STATISTIC_TYPE_TYPE
    override fun identifier() = identifier
}

@Serializable
data class StatisticType(
    val id: StatisticTypeId,
    val name: Name = Name.init(id),
) : Element<StatisticTypeId> {

    override fun id() = id
    override fun name() = name

    override fun canDelete(state: State) = DeleteResult(id)

    override fun validate(state: State) = validate(state, listOf(id))

    fun validate(state: State, usedIds: List<StatisticTypeId>) = doNothing()

}