package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

const val VERSION_KEY = "version"
const val ELEMENTS_KEY = "elements"

fun mergeMods(version: Int, mods: List<JsonElement>): JsonElement {
    val merged = mutableMapOf<String, JsonElement>()

    merged[VERSION_KEY] = JsonPrimitive(version)
    merged[ELEMENTS_KEY] = JsonObject(emptyMap())

    return JsonObject(merged)
}