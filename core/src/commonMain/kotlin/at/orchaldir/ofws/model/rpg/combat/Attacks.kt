package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class AttacksType {
    Alternatives,
    Simple,
    Undefined,
}

@Serializable
sealed class Attacks {

    fun getType() = when (this) {
        is AttackAlternatives -> AttacksType.Alternatives
        is SimpleAttack -> AttacksType.Simple
        is UndefinedAttacks -> AttacksType.Undefined
    }

    fun contains(type: DamageTypeId): Boolean = when (this) {
        is AttackAlternatives -> list.any { it.contains(type) }
        is SimpleAttack -> attack.contains(type)
        UndefinedAttacks -> false
    }

    fun contains(statistic: StatisticId): Boolean = when (this) {
        is AttackAlternatives -> list.any { it.contains(statistic) }
        is SimpleAttack -> attack.contains(statistic)
        UndefinedAttacks -> false
    }
}

@Serializable
@SerialName("Alternatives")
data class AttackAlternatives(
    val list: List<Attacks>,
) : Attacks()

@Serializable
@SerialName("Simple")
data class SimpleAttack(
    val attack: MeleeAttack = MeleeAttack(),
    val count: Int = 1,
) : Attacks()

@Serializable
@SerialName("Undefined")
data object UndefinedAttacks : Attacks()
