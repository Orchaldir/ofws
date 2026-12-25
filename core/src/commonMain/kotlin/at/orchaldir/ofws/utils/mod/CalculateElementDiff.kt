package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlin.collections.set

fun calculateElementDiff(old: JsonObject, new: JsonObject): JsonObject? {
    val changed = mutableMapOf<String, JsonElement>()
    val removed = mutableListOf<String>()

    new.forEach { (id, newField) ->
        val oldField = old[id]

        changed[id] = when (oldField) {
            is JsonArray -> newField as? JsonArray ?: error("")
            is JsonObject -> if (newField is JsonObject) {
                calculateElementDiff(oldField, newField) ?: return@forEach
            } else {
                error("")
            }
            is JsonPrimitive -> if (newField is JsonPrimitive) {
                if (oldField.content != newField.content) {
                    newField
                } else {
                    return@forEach
                }
            } else {
                error("")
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