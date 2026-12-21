package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

const val VERSION_KEY = "version"
const val ELEMENTS_KEY = "elements"

data class ModFile(
    val modName: String,
    val data: JsonElement,
)

fun mergeMods(version: Int, mods: List<ModFile>): JsonElement {
    val merged = mutableMapOf<String, JsonElement>()

    merged[VERSION_KEY] = JsonPrimitive(version)
    merged[ELEMENTS_KEY] = JsonObject(emptyMap())

    mods.forEach {
        mergeMod(version, merged, it)
    }

    return JsonObject(merged)
}

private fun mergeMod(version: Int, merged: MutableMap<String, JsonElement>, mod: ModFile) {
    if (mod.data !is JsonObject) {
        error("Mod '${mod.modName}' is not a json object!")
    }
    if (!mod.data.containsKey(VERSION_KEY)) {
        error("Mod '${mod.modName}' has no version!")
    }
}