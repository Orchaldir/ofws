package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

fun mergeElements(modName: String, base: JsonObject, update: JsonObject): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()

    base.forEach { (key, value) ->
        merged[key] = value
    }

    update.forEach { (key, updateValue) ->
        if (merged.containsKey(key)) {
            when (val baseValue = merged[key]!!) {
                is JsonArray -> TODO()
                is JsonObject -> if (updateValue is JsonObject) {
                    merged[key] = mergeElements(modName, baseValue, updateValue)
                } else {
                    TODO()
                }
                is JsonPrimitive -> if (updateValue is JsonPrimitive) {
                    merged[key] = updateValue
                } else {
                    TODO()
                }
            }
        } else {
            merged[key] = updateValue
        }
    }

    return JsonObject(merged)
}
