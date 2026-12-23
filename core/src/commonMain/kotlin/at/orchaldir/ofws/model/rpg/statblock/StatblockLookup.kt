package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class StatblockLookupType {
    ModifyTemplate,
    Undefined,
    Unique,
    UseTemplate,
}

@Serializable
sealed class StatblockLookup {

    fun getType() = when (this) {
        is ModifyStatblockOfTemplate -> StatblockLookupType.ModifyTemplate
        UndefinedStatblockLookup -> StatblockLookupType.Undefined
        is UniqueStatblock -> StatblockLookupType.Unique
        is UseStatblockOfTemplate -> StatblockLookupType.UseTemplate
    }


    fun contains(statistic: StatisticId) = when (this) {
        is ModifyStatblockOfTemplate -> update.statistics.containsKey(statistic)
        UndefinedStatblockLookup -> false
        is UniqueStatblock -> statblock.statistics.containsKey(statistic)
        is UseStatblockOfTemplate -> false
    }

    fun contains(id: CharacterTemplateId) = when (this) {
        UndefinedStatblockLookup -> false
        is UniqueStatblock ->false
        is UseStatblockOfTemplate -> template == id
        is ModifyStatblockOfTemplate -> template == id
    }

    fun validate(state: ServerState, usedIds: List<CharacterTemplateId> = emptyList()) = when (this) {
        is ModifyStatblockOfTemplate -> {
            state.elements.getCharacterTemplateStorage().require(template)
            update.validate(state)
        }
        UndefinedStatblockLookup -> doNothing()
        is UniqueStatblock -> statblock.validate(state)
        is UseStatblockOfTemplate -> state.elements.getCharacterTemplateStorage().require(template)
    }

}

@Serializable
@SerialName("Modify")
data class ModifyStatblockOfTemplate(
    val template: CharacterTemplateId,
    val update: Statblock = Statblock(),
) : StatblockLookup()

@Serializable
@SerialName("Undefined")
data object UndefinedStatblockLookup : StatblockLookup()

@Serializable
@SerialName("Unique")
data class UniqueStatblock(
    val statblock: Statblock = Statblock(),
) : StatblockLookup()

@Serializable
@SerialName("Template")
data class UseStatblockOfTemplate(
    val template: CharacterTemplateId,
) : StatblockLookup()