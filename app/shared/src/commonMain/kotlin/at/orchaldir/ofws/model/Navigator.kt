package at.orchaldir.ofws.model

import at.orchaldir.ofws.*
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.Id

data class Navigator(
    private val onUpdate: (NavRoute) -> Unit,
    private val onBack: () -> Unit,
) {
    fun back() = onBack()

    fun edit(id: CharacterTemplateId) = onUpdate(CharacterTemplateNavRoute.Edit(id))
    fun edit(id: DamageTypeId) = onUpdate(DamageTypeNavRoute.Edit(id))
    fun edit(id: StatisticId) = onUpdate(StatisticNavRoute.Edit(id))
    fun edit(id: StatisticTypeId) = onUpdate(StatisticTypeNavRoute.Edit(id))
    fun edit(id: UserId) = onUpdate(UserNavRoute.Edit(id))

    fun editElement(id: Id) = when (id) {
        is CharacterTemplateId -> edit(id)
        is DamageTypeId -> edit(id)
        is StatisticId -> edit(id)
        is StatisticTypeId -> edit(id)
        is UserId -> edit(id)
        else -> error("Cannot edit unsupported element type ${id.type()}!")
    }

    fun showDetails(id: CharacterTemplateId) = onUpdate(CharacterTemplateNavRoute.Details(id))
    fun showDetails(id: DamageTypeId) = onUpdate(DamageTypeNavRoute.Details(id))
    fun showDetails(id: StatisticId) = onUpdate(StatisticNavRoute.Details(id))
    fun showDetails(id: StatisticTypeId) = onUpdate(StatisticTypeNavRoute.Details(id))
    fun showDetails(id: UserId) = onUpdate(UserNavRoute.Details(id))

    fun showElementDetails(id: Id) = when (id) {
        is CharacterTemplateId -> showDetails(id)
        is DamageTypeId -> showDetails(id)
        is StatisticId -> showDetails(id)
        is StatisticTypeId -> showDetails(id)
        is UserId -> showDetails(id)
        else -> error("Cannot show details of unsupported element type ${id.type()}!")
    }

}
