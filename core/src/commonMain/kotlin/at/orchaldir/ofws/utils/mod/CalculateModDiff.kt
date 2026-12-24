package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

fun calculateModDiff(old: ModFile, new: ModFile): JsonObject {
    val diff = mutableMapOf<String, JsonElement>()
    val changedElements = mutableMapOf<String, JsonObject>()

    val oldVersion = old.getVersion()
    val newVersion = new.getVersion()

    require(oldVersion == newVersion) {
        "Cannot calculate the difference of 2 mods with different version!"
    }

    diff[VERSION_KEY] = JsonPrimitive(newVersion)
    diff[ELEMENTS_KEY] = JsonObject(changedElements)

    new.getElements().forEach { (id, element) ->
        require(element is JsonObject) {
            "Element '$id' of new state is not a json object!"
        }

        changedElements[id] = element
    }

    return JsonObject(diff)
}