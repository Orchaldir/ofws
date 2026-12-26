package at.orchaldir.ofws

import at.orchaldir.ofws.utils.Id
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute

@Serializable
sealed interface ElementNavRoute<ID: Id> : NavRoute {
    @Serializable
    class All<ID: Id> : ElementNavRoute<ID>

    @Serializable
    data class Details<ID: Id>(val id: ID) : ElementNavRoute<ID>

    @Serializable
    data class Edit<ID: Id>(val id: ID) : ElementNavRoute<ID>
}

@Serializable
data object LookupStatisticOverview : NavRoute
