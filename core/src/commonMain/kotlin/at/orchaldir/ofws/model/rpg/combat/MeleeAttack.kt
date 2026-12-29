package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.titlecaseFirstChar
import kotlinx.serialization.Serializable

@Serializable
data class MeleeAttack(
    val name: Name = Name.init("Attack"),
    val effect: AttackEffect = UndefinedAttackEffect,
) {

    companion object {
        fun init(name: String, effect: AttackEffect = UndefinedAttackEffect) =
            MeleeAttack(Name.init(name), effect)
    }

    fun contains(type: DamageTypeId) = effect.contains(type)
    fun contains(statistic: StatisticId) = effect.contains(statistic)

    fun validate(state: ServerState) = effect.validate(state)
}