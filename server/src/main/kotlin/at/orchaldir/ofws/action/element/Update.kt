package at.orchaldir.ofws.action.element

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.redux.noFollowUps

fun <ID : Id, ELEMENT : Element<ID>> updateElement(
    state: ServerState,
    element: ELEMENT,
): Pair<ServerState, List<Action>> {
    val storage = state.elements.getStorage<ID, ELEMENT>(element.id())

    storage.require(element.id())
    element.validate(state)

    return noFollowUps(state.update { it.updateStorage(storage.update(element)) })
}

