package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.ServerState

fun <ID: Id, ELEMENT: Element<ID>> detectDependencyCircle(
    state: ServerState,
    id: ID,
    usedIds: List<ID>,
    validate: (ELEMENT, List<ID>) -> Unit,
) {
    val next = state.elements.getStorage<ID, ELEMENT>(id)
        .getOrThrow(id)
    val nextUsedIds = usedIds + id

    require(id !in usedIds) {
        val nextTexts = nextUsedIds.map { it.identifier() }

        "${id.plural()} are based one each other: $nextTexts"
    }

    validate(next, nextUsedIds)
}