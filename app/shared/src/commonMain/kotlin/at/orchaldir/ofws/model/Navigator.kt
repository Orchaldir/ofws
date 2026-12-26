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

    fun <ID : Id> editElement(id: ID) = onUpdate(ElementNavRoute.Edit(id))

    fun <ID : Id> showElementDetails(id: ID) = onUpdate(ElementNavRoute.Details(id))

}
