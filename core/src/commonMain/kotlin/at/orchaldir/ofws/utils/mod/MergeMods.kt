package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

fun mergeMods(mods: List<JsonElement>): JsonElement {
    val merged = mutableMapOf<String, JsonElement>()

    return JsonObject(merged)
}