package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

fun calculateDiff(old: JsonObject, new: JsonObject): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()

    return JsonObject(merged)
}