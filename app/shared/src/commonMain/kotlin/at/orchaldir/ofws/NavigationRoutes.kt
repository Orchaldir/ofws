package at.orchaldir.ofws

import at.orchaldir.ofws.utils.Id
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute

@Serializable
sealed interface ElementNavRoute : NavRoute {
    @Serializable
    class All(val type: String) : ElementNavRoute

    @Serializable
    data class Details<ID : Id>(val id: ID) : ElementNavRoute

    @Serializable
    data class Edit<ID : Id>(val id: ID) : ElementNavRoute
}

@Serializable
data object LookupStatisticOverview : NavRoute
