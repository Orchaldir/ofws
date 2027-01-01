package at.orchaldir.ofws.utils.io
import at.orchaldir.ofws.model.JSON_FILE_TYPE
import at.orchaldir.ofws.model.LOAD_ORDER_FILE_NAME
import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.MODS_FOLDER
import at.orchaldir.ofws.utils.ELEMENTS
import at.orchaldir.ofws.utils.load
import at.orchaldir.ofws.utils.mod.ModFile
import at.orchaldir.ofws.utils.mod.mergeMods
import at.orchaldir.ofws.utils.prettyJson
import at.orchaldir.ofws.utils.save
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import mu.KotlinLogging
import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.div
import kotlin.io.path.exists

private val logger = KotlinLogging.logger {}

// apply

fun applyLoadOrder(dataPath: String, loadOrder: List<String>): Boolean {
    val mergedDataPath = Path(dataPath) / MERGED_DATA_FOLDER

    if (mergedDataPath.exists()) {
        logger.warn { "applyLoadOrder(): $mergedDataPath already exists!" }
        return false
    }

    if (!mergedDataPath.toFile().mkdir()) {
        logger.warn { "applyLoadOrder(): Could create $mergedDataPath!" }
        return false
    }

    val modsPath = Path(dataPath) / MODS_FOLDER

    logger.info { "applyLoadOrder(): mods=$modsPath merged=$mergedDataPath loadOrder=$loadOrder" }

    ELEMENTS.forEach { elementType ->
        val mods = loadElementData(modsPath, elementType, loadOrder)

        val mergedElementData = mergeMods(MODEL_VERSION, mods)

        saveElementData( mergedDataPath, elementType, mergedElementData)
    }

    return true
}

fun loadElementData(
    modsPath: Path,
    elementType: String,
    loadOrder: List<String>,
): List<ModFile> {
    logger.info { "loadElementData(): elementType=$elementType" }

    return loadOrder.map { mod ->
        val data  = (modsPath / mod / "$elementType.$JSON_FILE_TYPE").toFile().readText()

        ModFile(
            mod,
            Json.parseToJsonElement(data).jsonObject,
        )
    }
}

fun saveElementData(
    modsPath: Path,
    elementType: String,
    data: JsonObject,
) {
    logger.info { "saveElementData(): elementType=$elementType" }

    val file = (modsPath / "$elementType.$JSON_FILE_TYPE").toFile()

    file.createNewFile()
    file.writeText(prettyJson.encodeToString(data))
}

// load

fun loadLoadOrder(dataPath: String): List<String> {
    logger.info { "loadLoadOrder(): path=$dataPath" }

    return load(dataPath, LOAD_ORDER_FILE_NAME)
}

// save

fun saveLoadOrder(dataPath: String, loadOrder: List<String>) {

    logger.info { "saveLoadOrder(): path=$dataPath loadOrder=$loadOrder" }

    save(dataPath, LOAD_ORDER_FILE_NAME, loadOrder)
}