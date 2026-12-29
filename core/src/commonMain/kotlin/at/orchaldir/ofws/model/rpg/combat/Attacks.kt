package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.doNothing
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

    fun validate(state: ServerState): Unit = when (this) {
        is AttackAlternatives -> {
            list.forEach { it.validate(state) }
            require(list.size > 1) { "Count of alternative attacks must be greater 1!" }
        }

        is SimpleAttack -> {
            attack.validate(state)
            require(count > 0) { "Count of simple attacks must be greater 0!" }
        }

        UndefinedAttacks -> doNothing()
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
