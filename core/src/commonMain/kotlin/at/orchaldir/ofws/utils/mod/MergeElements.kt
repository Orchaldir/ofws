package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

fun mergeElements(base: JsonObject, update: JsonObject): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()

    base.forEach { (key, value) ->
        merged[key] = value
    }

    update.forEach { (key, value) ->
        merged[key] = value
    }

    return JsonObject(merged)
}
