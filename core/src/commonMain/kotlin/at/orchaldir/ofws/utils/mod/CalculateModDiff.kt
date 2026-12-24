package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonPrimitive

fun calculateModDiff(old: ModFile, new: ModFile): JsonObject {
    val diff = mutableMapOf<String, JsonElement>()
    val changedElements = mutableMapOf<String, JsonObject>()

    diff[VERSION_KEY] = JsonPrimitive(0)
    diff[ELEMENTS_KEY] = JsonObject(changedElements)

    return JsonObject(diff)
}