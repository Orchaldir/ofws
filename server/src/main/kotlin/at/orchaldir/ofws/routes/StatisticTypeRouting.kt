package at.orchaldir.ofws.routes

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.utils.redux.Store
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.resources.*
import io.ktor.server.resources.post
import io.ktor.server.response.*
import io.ktor.server.routing.routing

fun Application.configureStatisticTypeRouting(store: Store<Action, State>) {
    routing {
        get<StatisticTypeRoutes.Create> {
            handleNewElement(store, store.getState().storageState.getStatisticTypeStorage(), ::StatisticTypeId)
        }
        get<StatisticTypeRoutes.GetAll> {
            val state = store.getState()

            call.respond(state.storageState.getStatisticTypeStorage().getAll())
        }
        get<StatisticTypeRoutes.Get> { details ->
            handleGetElement(store.getState().storageState.getStatisticTypeStorage(), details.id)
        }
        get<StatisticTypeRoutes.Delete> { delete ->
            handleDeleteElement(store, delete.id)
        }
        post<StatisticTypeRoutes> {
            handleUpdateElement(store, call.receive<StatisticType>())
        }
    }
}
