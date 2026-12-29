package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValue
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class AttackEffectType {
    Damage,
    Undefined,
}

@Serializable
sealed class AttackEffect {

    fun getType() = when (this) {
        is Damage -> AttackEffectType.Damage
        is UndefinedAttackEffect -> AttackEffectType.Undefined
    }

    fun contains(type: DamageTypeId) = when (this) {
        is Damage -> damageType == type
        is UndefinedAttackEffect -> false
    }

    fun contains(statistic: StatisticId) = when (this) {
        is Damage -> amount.isBasedOn(statistic)
        is UndefinedAttackEffect -> false
    }

    fun isEmpty() = this is UndefinedAttackEffect

    fun validate(state: ServerState) = when (this) {
        is Damage -> {
            amount.validate(state, emptyList())
            state.elements.getDamageTypeStorage().require(damageType)
        }

        UndefinedAttackEffect -> doNothing()
    }
}

@Serializable
@SerialName("Damage")
data class Damage(
    val amount: StatisticBasedValue,
    val damageType: DamageTypeId,
) : AttackEffect()

@Serializable
@SerialName("Undefined")
data object UndefinedAttackEffect : AttackEffect()
