package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

fun calculateModDiff(old: ModFile, new: ModFile): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()

    return JsonObject(merged)
}