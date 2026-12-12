package at.orchaldir.ofws

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute

@Serializable
sealed interface StatisticNavRoute : NavRoute {
    @Serializable
    data object All : StatisticNavRoute

    @Serializable
    data class Details(val id: StatisticId) : StatisticNavRoute

    @Serializable
    data class Edit(val id: StatisticId) : StatisticNavRoute
}

@Serializable
sealed interface StatisticTypeNavRoute : NavRoute {
    @Serializable
    data object All : StatisticTypeNavRoute

    @Serializable
    data class Details(val id: StatisticTypeId) : StatisticNavRoute

    @Serializable
    data class Edit(val id: StatisticTypeId) : StatisticTypeNavRoute
}

@Serializable
sealed interface UserNavRoute : NavRoute {
    @Serializable
    data object All : UserNavRoute

    @Serializable
    data class Edit(val id: UserId) : UserNavRoute
}
