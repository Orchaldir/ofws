package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.name.Name

interface Id {
    fun type(): String

    fun plural() = type() + "s"

    fun identifier(): String

    fun origin(): String = identifier()
        .substringBeforeLast('_')

    fun index(): Int = identifier()
        .substringAfterLast('_')
        .toInt()

    fun print() = "${type()} ${identifier()}"
}

fun createIdentifier(origin: String, index: Int) = origin + '_' + index

interface Element<ID> {
    fun id(): ID
    fun name(): Name
    fun getUsage(state: ElementState): ElementUsage
    fun canDelete(state: ElementState) = getUsage(state).canDelete()
    fun validate(state: ServerState)
}

data class Storage<ID : Id, ELEMENT : Element<ID>>(
    private val elements: Map<ID, ELEMENT>,
    private val type: String,
) {
    constructor(element: ELEMENT) : this(listOf(element), element.id().type())
    constructor(id: ID) : this(id.type())

    constructor(elements: List<ELEMENT>) : this(
        elements,
        elements.first().id().type(),
    )

    constructor(elements: List<ELEMENT>, id: ID) : this(elements, id.type())

    constructor(elements: List<ELEMENT>, type: String) : this(
        elements.associateBy { it.id() },
        type,
    )

    constructor(type: String) : this(
        emptyMap(),
        type,
    )

    fun add(element: ELEMENT): Storage<ID, ELEMENT> {
        return Storage(elements + mapOf(element.id() to element), type)
    }

    fun remove(id: ID) = copy(elements = elements - setOf(id))

    fun update(element: ELEMENT) = copy(elements = elements + mapOf(element.id() to element))

    fun update(updated: List<ELEMENT>) = copy(elements = elements + updated.associateBy { it.id() })

    fun contains(id: ID) = elements.containsKey(id)

    fun getSize() = elements.size

    fun getType() = type

    // get indices

    fun getIds() = elements.keys

    fun getNextIndex(origin: String): Int {
        val usedIndices = getForOrigin(origin)
            .map { it.id().index() }
        val maxIndex = usedIndices
            .maxOrNull()
            ?: 0

        (0..maxIndex).forEach { index ->
            if (!usedIndices.contains(index)) {
                return index
            }
        }

        return maxIndex + 1
    }

    // get elements

    fun getAll() = elements.values

    fun getList() = getAll().toList()

    fun getMap() = elements

    fun getForOrigin(origin: String) = getAll()
        .filter { it.id().origin() == origin }

    fun getAllExcept(id: ID?) = elements.values
        .filter { it.id() != id }

    fun getAllExcept(ids: Set<ID>) = elements.values
        .filter { !ids.contains(it.id()) }

    fun getAllExcept(element: ELEMENT) = getAllExcept(element.id())

    fun get(id: ID) = elements[id]

    fun get(ids: Collection<ID>) = ids.mapNotNull { elements[it] }

    fun getOptional(id: ID?) = if (id != null) {
        elements[id]
    } else {
        null
    }

    fun getAny() = elements.values.firstOrNull()

    fun getAnyOrThrow() = elements.values.firstOrNull()
        ?: throw IllegalArgumentException("No element of type $type available!")

    fun getOrThrow(id: ID, message: () -> String) =
        elements[id] ?: throw IllegalArgumentException(message())

    fun getOrThrow(id: ID) = getOrThrow(id) { "Requires unknown ${id.print()}!" }

    fun getOrThrow(ids: Collection<ID>) = ids.map { getOrThrow(it) }

    // requires

    fun require(id: ID) {
        require(contains(id)) { "Requires unknown ${id.print()}!" }
    }

    fun requireOptional(id: ID?) {
        if (id != null) {
            require(id)
        }
    }

    fun requireOptional(id: ID?, message: () -> String) {
        if (id != null) {
            require(id, message)
        }
    }

    fun require(ids: Collection<ID>) = ids.forEach { require(it) }

    fun requireOptional(ids: Collection<ID?>) = ids.forEach { requireOptional(it) }

    fun require(id: ID, message: () -> String) {
        require(contains(id)) { message() }
    }
}
