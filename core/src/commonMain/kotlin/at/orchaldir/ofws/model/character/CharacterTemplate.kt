package at.orchaldir.ofws.model.character

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.combat.Attacks
import at.orchaldir.ofws.model.rpg.combat.UndefinedAttacks
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.StatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UndefinedStatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getCharacterTemplatesBasedOn
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val CHARACTER_TEMPLATE = "Character Template"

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
    val attacks: Attacks = UndefinedAttacks,
) : Element<CharacterTemplateId> {

    override fun id() = id
    override fun name() = name

    fun contains(statistic: StatisticId) = attacks.contains(statistic) || statblock.contains(statistic)

    override fun getUsage(state: ElementState) = ElementUsage(id)
        .addElements(state.getCharacterTemplatesBasedOn(id))

    override fun validate(state: ServerState) = validate(state, listOf(id))

    fun validate(state: ServerState, usedIds: List<CharacterTemplateId>) {
        attacks.validate(state)
        statblock.validate(state, usedIds)
    }

}