package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import kotlinx.serialization.Serializable

@Serializable
data class MeleeAttack(
    val name: String = "Attack",
    val effect: AttackEffect = UndefinedAttackEffect,
) {
    fun contains(type: DamageTypeId) = effect.contains(type)
    fun contains(statistic: StatisticId) = effect.contains(statistic)

    fun validate(state: ServerState) = effect.validate(state)
}