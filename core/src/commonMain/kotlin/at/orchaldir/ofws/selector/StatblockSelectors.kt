package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.StatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UndefinedStatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.utils.ElementState

fun ElementState.getStatblock(id: CharacterTemplateId): Statblock {
    val template = getCharacterTemplateStorage().getOrThrow(id)
    return getStatblock(template.statblock)
}

fun ElementState.getStatblock(lookup: StatblockLookup) = when (lookup) {
    is ModifyStatblockOfTemplate -> {
        val base = getStatblock(lookup.template)

        lookup.update.applyTo(base)
    }
    UndefinedStatblockLookup -> Statblock()
    is UniqueStatblock -> lookup.statblock
    is UseStatblockOfTemplate -> getStatblock(lookup.template)
}