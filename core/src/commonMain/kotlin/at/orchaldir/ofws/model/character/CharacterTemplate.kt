package at.orchaldir.ofws.model.character

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.StatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UndefinedStatblockLookup
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getCharacterTemplatesUsing
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val CHARACTER_TEMPLATE = "CharacterTemplate"

@JvmInline
@Serializable
value class CharacterTemplateId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = CHARACTER_TEMPLATE
    override fun identifier() = identifier
}

@Serializable
data class CharacterTemplate(
    val id: CharacterTemplateId,
    val name: Name = Name.init(id),
    val statblock: StatblockLookup = UndefinedStatblockLookup,
) : Element<CharacterTemplateId> {

    override fun id() = id
    override fun name() = name

    override fun getUsage(state: ElementState) = ElementUsage(id)
        .addElements(state.getCharacterTemplatesUsing(id))

    override fun validate(state: ServerState) = validate(state, listOf(id))

    fun validate(state: ServerState, usedIds: List<CharacterTemplateId>) {
        statblock.validate(state, usedIds)
    }

}