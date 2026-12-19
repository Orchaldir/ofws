package at.orchaldir.ofws.action.element

import at.orchaldir.ofws.action.Action
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.redux.noFollowUps


fun reduceUpdateElement(
    state: ServerState,
    element: Element<*>,
): Pair<ServerState, List<Action>> = when (element) {
    is CharacterTemplate -> updateElement(state, element)
    is Statistic -> updateElement(state, element)
    is StatisticType -> updateElement(state, element)
    is User -> updateElement(state, element)
    else -> error("Updating is not supported!")
}

fun <ID : Id, ELEMENT : Element<ID>, Action> updateElement(
    state: ServerState,
    element: ELEMENT,
): Pair<ServerState, List<Action>> {
    val storage = state.elements.getStorage<ID, ELEMENT>(element.id())

    storage.require(element.id())
    element.validate(state)

    return noFollowUps(state.update { it.updateStorage(storage.update(element)) })
}

