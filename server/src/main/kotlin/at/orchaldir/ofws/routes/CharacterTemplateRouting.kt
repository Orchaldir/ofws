package at.orchaldir.ofws.routes

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.utils.redux.Store
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.resources.*
import io.ktor.server.resources.post
import io.ktor.server.response.*
import io.ktor.server.routing.routing

fun Application.configureCharacterTemplateRouting(store: Store<Action, ServerState>) {
    routing {
        get<CharacterTemplateRoutes.Create> {
            handleNewElement(store, store.getState().elements.getCharacterTemplateStorage(), ::CharacterTemplateId)
        }
        get<CharacterTemplateRoutes.GetAll> {
            val state = store.getState()

            call.respond(state.elements.getCharacterTemplateStorage().getAll())
        }
        get<CharacterTemplateRoutes.Get> { details ->
            handleGetElement(store.getState().elements.getCharacterTemplateStorage(), details.id)
        }
        get<CharacterTemplateRoutes.Delete> { delete ->
            handleDeleteElement(store, delete.id)
        }
        post<CharacterTemplateRoutes> {
            handleUpdateElement(store, call.receive<CharacterTemplate>())
        }
    }
}
