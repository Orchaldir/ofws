package at.orchaldir.ofws

import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute

@Serializable
sealed interface CharacterTemplateNavRoute : NavRoute {
    @Serializable
    data object All : CharacterTemplateNavRoute

    @Serializable
    data class Details(val id: CharacterTemplateId) : CharacterTemplateNavRoute

    @Serializable
    data class Edit(val id: CharacterTemplateId) : CharacterTemplateNavRoute
}

@Serializable
sealed interface DamageTypeNavRoute : NavRoute {
    @Serializable
    data object All : DamageTypeNavRoute

    @Serializable
    data class Details(val id: DamageTypeId) : DamageTypeNavRoute

    @Serializable
    data class Edit(val id: DamageTypeId) : DamageTypeNavRoute
}

@Serializable
sealed interface StatisticNavRoute : NavRoute {
    @Serializable
    data object All : StatisticNavRoute

    @Serializable
    data class Details(val id: StatisticId) : StatisticNavRoute

    @Serializable
    data class Edit(val id: StatisticId) : StatisticNavRoute

    @Serializable
    data object LookupOverview : StatisticNavRoute
}

@Serializable
sealed interface StatisticTypeNavRoute : NavRoute {
    @Serializable
    data object All : StatisticTypeNavRoute

    @Serializable
    data class Details(val id: StatisticTypeId) : StatisticTypeNavRoute

    @Serializable
    data class Edit(val id: StatisticTypeId) : StatisticTypeNavRoute
}

@Serializable
sealed interface UserNavRoute : NavRoute {
    @Serializable
    data object All : UserNavRoute

    @Serializable
    data class Details(val id: UserId) : UserNavRoute

    @Serializable
    data class Edit(val id: UserId) : UserNavRoute
}
