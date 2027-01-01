package at.orchaldir.ofws.utils
import at.orchaldir.ofws.model.LOAD_ORDER_FILE_NAME
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun loadLoadOrder(dataPath: String): List<String> {

    logger.info { "loadLoadOrder(): path=$dataPath" }

    return load(dataPath, LOAD_ORDER_FILE_NAME)
}

fun saveLoadOrder(dataPath: String, loadOrder: List<String>) {

    logger.info { "saveLoadOrder(): path=$dataPath loadOrder=$loadOrder" }

    save(dataPath, LOAD_ORDER_FILE_NAME, loadOrder)
}