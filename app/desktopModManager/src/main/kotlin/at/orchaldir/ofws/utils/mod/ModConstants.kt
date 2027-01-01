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

fun getVersion1(json: JsonObject, text: String) =
    json[VERSION_KEY]?.jsonPrimitive?.int ?: error("$text has no version!")

fun getElements1(json: JsonObject) = json[ELEMENTS_KEY]?.jsonObject ?: JsonObject(emptyMap())

data class ModFile(
    val modName: String,
    val data: JsonObject,
) {

    fun getVersion() = getVersion1(data, "Mod '$modName'")
    fun getElements() = getElements1(data)

}
