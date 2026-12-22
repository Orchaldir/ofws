package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

const val VERSION_KEY = "version"
const val ELEMENTS_KEY = "elements"
const val ID_KEY = "id"

data class ModFile(
    val modName: String,
    val data: JsonElement,
)

fun mergeMods(version: Int, mods: List<ModFile>): JsonElement {
    val merged = mutableMapOf<String, JsonElement>()
    val mergedElements = mutableMapOf<String, JsonObject>()

    merged[VERSION_KEY] = JsonPrimitive(version)

    mods.forEach {
        mergeMod(version, mergedElements, it)
    }


    merged[ELEMENTS_KEY] = JsonObject(mergedElements)

    return JsonObject(merged)
}

private fun mergeMod(version: Int, mergedElements: MutableMap<String, JsonObject>, mod: ModFile) {
    require(mod.data is JsonObject) {
        "Mod '${mod.modName}' is not a json object!"
    }

    val modVersion = mod.data[VERSION_KEY]?.jsonPrimitive?.int ?: error("Mod '${mod.modName}' has no version!")

    require(version == modVersion) {
        "Mod '${mod.modName}' has wrong version '$modVersion'!"
    }

    val elements = mod.data[ELEMENTS_KEY]?.jsonObject ?: error("Mod '${mod.modName}' has no elements!")

    elements.forEach { (id, element) ->
        require(element is JsonObject) {
            "Element '$id' of mod '${mod.modName}' is not a json object!"
        }

        val innerId = element[ID_KEY]?.jsonPrimitive?.content ?: error("Element '$id' of mod '${mod.modName}' has no id!")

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