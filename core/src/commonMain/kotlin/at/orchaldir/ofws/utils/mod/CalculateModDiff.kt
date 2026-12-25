package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

fun calculateModDiff(old: JsonObject, new: JsonObject): JsonObject {
    val diff = mutableMapOf<String, JsonElement>()
    val changedElements = mutableMapOf<String, JsonObject>()
    val removedElements = mutableListOf<String>()

    val oldVersion = getVersion1(old, "Old state")
    val newVersion = getVersion1(new, "New state")

    require(oldVersion == newVersion) {
        "Cannot calculate the difference with different versions!"
    }

    val oldElements = getElements1(old)
    val newElements = getElements1(new)

    newElements.forEach { (id, element) ->
        require(element is JsonObject) {
            "Element '$id' of the new state is not a json object!"
        }
        val oldElement = oldElements[id]

        changedElements[id] = if (oldElement == null) {
            element
        }
        else {
            require(oldElement is JsonObject) {
                "Element '$id' of the old state is not a json object!"
            }
            calculateElementDiff(id, oldElement, element) ?: return@forEach
        }
    }

    oldElements.keys.forEach { id ->
        if (!newElements.containsKey(id)) {
            removedElements.add(id)
        }
    }

    diff[VERSION_KEY] = JsonPrimitive(newVersion)

    if (changedElements.isNotEmpty()) {
        diff[ELEMENTS_KEY] = JsonObject(changedElements)
    }

    if (removedElements.isNotEmpty()) {
        diff[ELEMENTS_REMOVED_KEY] = JsonArray(removedElements.sorted().map { JsonPrimitive(it) })
    }

    return JsonObject(diff)
}