package at.orchaldir.ofws.action.element

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.redux.noFollowUps

fun reduceDeleteElement(
    state: ServerState,
    id: Id,
): Pair<ServerState, List<Action>> {
    return deleteElement(state, id)
}

fun <ID : Id, ELEMENT : Element<ID>, Action> deleteElement(
    state: ServerState,
    id: ID,
): Pair<ServerState, List<Action>> {
    val storage = state.elements.getStorage<ID, ELEMENT>(id)
    val element = storage.getOrThrow(id)

    element.canDelete(state.elements).validate()

    return noFollowUps(state.updateStorageState { it.updateStorage(storage.remove(id)) })
}
