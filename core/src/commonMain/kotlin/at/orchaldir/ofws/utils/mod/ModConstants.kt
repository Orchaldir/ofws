package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonObject

const val VERSION_KEY = "version"
const val ELEMENTS_KEY = "elements"
const val ID_KEY = "id"

data class ModFile(
    val modName: String,
    val data: JsonObject,
)
