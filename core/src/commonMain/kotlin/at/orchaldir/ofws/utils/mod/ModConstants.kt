package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

const val VERSION_KEY = "version"
const val ELEMENTS_KEY = "elements"
const val ELEMENTS_REMOVED_KEY = "elementsRemoved"
const val FIELDS_REMOVED_KEY = "fieldsRemoved"
const val ID_KEY = "id"

data class ModFile(
    val modName: String,
    val data: JsonObject,
) {

    fun getVersion() = data[VERSION_KEY]?.jsonPrimitive?.int ?: error("Mod '${modName}' has no version!")
    fun getElements() = data[ELEMENTS_KEY]?.jsonObject ?: JsonObject(emptyMap())

}
