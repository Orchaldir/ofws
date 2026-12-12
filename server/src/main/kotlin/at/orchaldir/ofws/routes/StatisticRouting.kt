package at.orchaldir.ofws.routes

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.redux.Store
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.resources.*
import io.ktor.server.resources.post
import io.ktor.server.response.*
import io.ktor.server.routing.routing

fun Application.configureStatisticRouting(store: Store<Action, State>) {
    routing {
        get<StatisticRoutes.Create> {
            handleNewElement(store, store.getState().storageState.getStatisticStorage(), ::StatisticId)
        }
        get<StatisticRoutes.GetAll> {
            val state = store.getState()

            call.respond(state.storageState.getStatisticStorage().getAll())
        }
        get<StatisticRoutes.Get> { details ->
            handleGetElement(store.getState().storageState.getStatisticStorage(), details.id)
        }
        get<StatisticRoutes.Delete> { delete ->
            handleDeleteElement(store, delete.id)
        }
        post<StatisticRoutes> {
            handleUpdateElement(store, call.receive<Statistic>())
        }
    }
}
