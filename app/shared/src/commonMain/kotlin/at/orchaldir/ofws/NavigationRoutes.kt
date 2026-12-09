package at.orchaldir.ofws

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.user.User
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute

@Serializable
sealed interface StatisticNavRoute : NavRoute {
    @Serializable
    data object All : StatisticNavRoute

    @Serializable
    data class Details(val statistic: Statistic) : StatisticNavRoute

    @Serializable
    data class Edit(val statistic: Statistic) : StatisticNavRoute
}

@Serializable
sealed interface StatisticTypeNavRoute : NavRoute {
    @Serializable
    data object All : StatisticTypeNavRoute

    @Serializable
    data class Details(val type: StatisticType) : StatisticNavRoute

    @Serializable
    data class Edit(val type: StatisticType) : StatisticTypeNavRoute
}

@Serializable
sealed interface UserNavRoute : NavRoute {
    @Serializable
    data object All : UserNavRoute

    @Serializable
    data class Edit(val user: User) : UserNavRoute
}
