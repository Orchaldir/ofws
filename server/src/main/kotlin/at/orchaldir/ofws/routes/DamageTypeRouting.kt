package at.orchaldir.ofws.routes

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.combat.DamageType
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.utils.redux.Store
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.resources.*
import io.ktor.server.resources.post
import io.ktor.server.response.*
import io.ktor.server.routing.routing

fun Application.configureDamageTypeRouting(store: Store<Action, ServerState>) {
    routing {
        get<DamageTypeRoutes.Create> {
            handleNewElement(store, store.getState().elements.getDamageTypeStorage(), ::DamageTypeId)
        }
        get<DamageTypeRoutes.GetAll> {
            val state = store.getState()

            call.respond(state.elements.getDamageTypeStorage().getAll())
        }
        get<DamageTypeRoutes.Get> { details ->
            handleGetElement(store.getState().elements.getDamageTypeStorage(), details.id)
        }
        get<DamageTypeRoutes.Delete> { delete ->
            handleDeleteElement(store, delete.id)
        }
        post<DamageTypeRoutes> {
            handleUpdateElement(store, call.receive<DamageType>())
        }
    }
}
