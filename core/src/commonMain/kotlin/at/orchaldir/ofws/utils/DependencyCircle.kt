package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.ServerState

fun <ID : Id, ELEMENT : Element<ID>> detectDependencyCircle(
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

fun <ID : Id, ELEMENT : Element<ID>> getDependencies(
    state: ElementState,
    id: ID,
    process: (ELEMENT, (ID) -> Unit) -> Unit,
): Set<ID> {
    val usedIds = mutableSetOf<ID>()

    getDependencies(state, id, usedIds, process)

    return usedIds
}

private fun <ID : Id, ELEMENT : Element<ID>> getDependencies(
    state: ElementState,
    id: ID,
    usedIds: MutableSet<ID>,
    process: (ELEMENT, (ID) -> Unit) -> Unit,
) {
    if (usedIds.contains(id)) {
        return
    }

    val next = state.getStorage<ID, ELEMENT>(id).getOrThrow(id)
    usedIds.add(id)

    process(next) { nextId ->
        getDependencies(state, nextId, usedIds, process)
    }
}