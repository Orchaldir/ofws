package at.orchaldir.ofws.utils

data class CannotDeleteException(
    val result: ElementUsage,
) : Exception("Cannot delete ${result.id.print()} because of ${result.countElements()} elements!")

data class ElementUsage(
    val id: Id,
    val map: MutableMap<String, MutableSet<Element<*>>> = mutableMapOf(),
) {
    fun <ID : Id, ELEMENT : Element<ID>> addElements(elements: Collection<ELEMENT>): ElementUsage {
        val first = elements.firstOrNull()?.id() ?: return this

        if (map.containsKey(first.type())) {
            map[first.type()]?.addAll(elements as Collection<Element<*>>)
        } else {
            map[first.type()] = elements.toMutableSet()
        }

        return this
    }

    fun <ID : Id, ELEMENT : Element<ID>> addElement(element: ELEMENT?): ElementUsage {
        if (element != null) {
            addElements(setOf(element))
        }

        return this
    }

    fun apply(function: (ElementUsage) -> Unit): ElementUsage {
        function.invoke(this)

        return this
    }

    fun countElements(): Int {
        var count = 0

        map.forEach { (_, ids) ->
            count += ids.size
        }

        return count
    }

    fun validateDeletable() {
        if (!canDelete()) {
            throw CannotDeleteException(this)
        }
    }

    fun canDelete() = map.isEmpty()

    fun isEmpty() = map.isEmpty()
}