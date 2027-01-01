package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonPrimitive


fun mergeMods(version: Int, mods: List<ModFile>): JsonObject {
    val merged = mutableMapOf<String, JsonElement>()
    val mergedElements = mutableMapOf<String, JsonObject>()

    merged[VERSION_KEY] = JsonPrimitive(version)

    mods.forEach {
        mergeMod(version, mergedElements, it)
    }

    if (mergedElements.isNotEmpty()) {
        merged[ELEMENTS_KEY] = JsonObject(mergedElements)
    }

    return JsonObject(merged)
}

private fun mergeMod(version: Int, mergedElements: MutableMap<String, JsonObject>, mod: ModFile) {
    val modVersion = mod.getVersion()

    require(version == modVersion) {
        "Mod '${mod.modName}' has wrong version '$modVersion'!"
    }

    val elements = mod.getElements()

    elements.forEach { (id, element) ->
        require(element is JsonObject) {
            "Element '$id' of mod '${mod.modName}' is not a json object!"
        }

        val innerId =
            element[ID_KEY]?.jsonPrimitive?.content ?: error("Element '$id' of mod '${mod.modName}' has no id!")

        require(id == innerId) {
            "Element '$id' of mod '${mod.modName}' has wrong id '$innerId'!"
        }

        mergedElements[id] = if (mergedElements.containsKey(id)) {
            mergeElements(mod.modName, id, mergedElements[id]!!, element)
        } else {
            element
        }
    }
}