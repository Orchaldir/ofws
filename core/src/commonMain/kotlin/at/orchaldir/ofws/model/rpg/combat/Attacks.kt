package at.orchaldir.ofws.model.rpg.combat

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
