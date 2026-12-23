package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class StatblockLookupType {
    Unique,
    UseTemplate,
    ModifyTemplate,
    Undefined,
}

@Serializable
sealed class StatblockLookup {

    fun getType() = when (this) {
        UndefinedStatblockLookup -> StatblockLookupType.Undefined
        is UniqueStatblock -> StatblockLookupType.Unique
        is UseStatblockOfTemplate -> StatblockLookupType.UseTemplate
        is ModifyStatblockOfTemplate -> StatblockLookupType.ModifyTemplate
    }


    fun contains(statistic: StatisticId) = when (this) {
        UndefinedStatblockLookup -> false
        is UniqueStatblock -> statblock.statistics.containsKey(statistic)
        is UseStatblockOfTemplate -> false
        is ModifyStatblockOfTemplate -> update.statistics.containsKey(statistic)
    }

    fun contains(id: CharacterTemplateId) = when (this) {
        UndefinedStatblockLookup -> false
        is UniqueStatblock ->false
        is UseStatblockOfTemplate -> template == id
        is ModifyStatblockOfTemplate -> template == id
    }

}

@Serializable
@SerialName("Unique")
data class UniqueStatblock(
    val statblock: Statblock,
) : StatblockLookup()

@Serializable
@SerialName("Template")
data class UseStatblockOfTemplate(
    val template: CharacterTemplateId,
) : StatblockLookup()

@Serializable
@SerialName("Modify")
data class ModifyStatblockOfTemplate(
    val template: CharacterTemplateId,
    val update: Statblock,
) : StatblockLookup()

@Serializable
@SerialName("Undefined")
data object UndefinedStatblockLookup : StatblockLookup()