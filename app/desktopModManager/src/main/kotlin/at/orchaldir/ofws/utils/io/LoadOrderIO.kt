package at.orchaldir.ofws.utils.io
import at.orchaldir.ofws.model.LOAD_ORDER_FILE_NAME
import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.utils.load
import at.orchaldir.ofws.utils.save
import mu.KotlinLogging
import kotlin.io.path.Path
import kotlin.io.path.div
import kotlin.io.path.exists

private val logger = KotlinLogging.logger {}

fun applyLoadOrder(dataPath: String, loadOrder: List<String>): Boolean {
    val mergedDataPath = Path(dataPath) / MERGED_DATA_FOLDER

    if (mergedDataPath.exists()) {
        logger.warn { "applyLoadOrder(): $mergedDataPath already exists!" }
        return false
    }

    logger.info { "applyLoadOrder(): path=$mergedDataPath loadOrder=$loadOrder" }

    return true
}

fun loadLoadOrder(dataPath: String): List<String> {

    logger.info { "loadLoadOrder(): path=$dataPath" }

    return load(dataPath, LOAD_ORDER_FILE_NAME)
}

fun saveLoadOrder(dataPath: String, loadOrder: List<String>) {

    logger.info { "saveLoadOrder(): path=$dataPath loadOrder=$loadOrder" }

    save(dataPath, LOAD_ORDER_FILE_NAME, loadOrder)
}