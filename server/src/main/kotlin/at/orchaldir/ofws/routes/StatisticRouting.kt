package at.orchaldir.ofws.routes

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.redux.Store
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.resources.*
import io.ktor.server.resources.post
import io.ktor.server.response.*
import io.ktor.server.routing.routing

fun Application.configureStatisticRouting(store: Store<Action, ServerState>) {
    routing {
        get<StatisticRoutes.Create> {
            handleNewElement(store, store.getState().elements.getStatisticStorage(), ::StatisticId)
        }
        get<StatisticRoutes.GetAll> {
            val state = store.getState()

            call.respond(state.elements.getStatisticStorage().getAll())
        }
        get<StatisticRoutes.Get> { details ->
            handleGetElement(store.getState().elements.getStatisticStorage(), details.id)
        }
        get<StatisticRoutes.Delete> { delete ->
            handleDeleteElement(store, delete.id)
        }
        post<StatisticRoutes> {
            handleUpdateElement(store, call.receive<Statistic>())
        }
    }
}
