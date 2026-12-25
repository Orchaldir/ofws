package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlin.collections.set

fun calculateElementDiff(
    element: String,
    old: JsonObject,
    new: JsonObject,
    path: String = "",
): JsonObject? {
    val changed = mutableMapOf<String, JsonElement>()
    val removed = mutableListOf<String>()

    new.forEach { (key, newField) ->
        val oldField = old[key]

        changed[key] = when (oldField) {
            is JsonArray -> newField as? JsonArray
                ?: error("Field '$path$key' of element '$element' must stay a list!")
            is JsonObject -> if (newField is JsonObject) {
                calculateElementDiff(element, oldField, newField, "$path$key.")
                    ?: return@forEach
            } else {
                error("Field '$path$key' of element '$element' must stay an object!")
            }
            is JsonPrimitive -> if (newField is JsonPrimitive) {
                if (oldField.content != newField.content) {
                    newField
                } else {
                    return@forEach
                }
            } else {
                error("Field '$path$key' of element '$element' must stay a primitive!")
            }
            null -> newField
        }
    }

    old.keys.forEach { id ->
        if (!new.containsKey(id)) {
            removed.add(id)
        }
    }

    if (changed.isEmpty() && removed.isEmpty()) {
        return null
    }

    if (removed.isNotEmpty()) {
        changed[FIELDS_REMOVED_KEY] = JsonArray(removed.sorted().map { JsonPrimitive(it) })
    }

    return JsonObject(changed)
}