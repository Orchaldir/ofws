package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

fun mergeElements(
    mod: String,
    element: String,
    base: JsonObject,
    update: JsonObject,
    path: String = "",
): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()

    base.forEach { (key, value) ->
        merged[key] = value
    }

    update.forEach { (key, updateValue) ->
        merged[key] = if (merged.containsKey(key)) {
            when (val baseValue = merged[key]!!) {
                is JsonArray -> updateValue as? JsonArray
                    ?: error("Json element '${updatePath(path, key)}' of element '$element' of mod '$mod' is not a list!")

                // TODO: full overwrite for different subclasses?
                is JsonObject -> if (updateValue is JsonObject) {
                    mergeElements(mod, element, baseValue, updateValue, updatePath(path, key))
                } else {
                    error(
                        "Json element '${
                            updatePath(path, key)
                        }' of element '$element' of mod '$mod' is not an object!"
                    )
                }

                is JsonPrimitive -> updateValue as? JsonPrimitive
                    ?: error(
                        "Json element '${
                            updatePath(path, key)
                        }' of element '$element' of mod '$mod' is not a primitive!"
                    )
            }
        } else {
            updateValue
        }
    }

    return JsonObject(merged)
}

private fun updatePath(path: String, key: String) = if (path.isEmpty()) {
    key
} else {
    "$path.$key"
}
