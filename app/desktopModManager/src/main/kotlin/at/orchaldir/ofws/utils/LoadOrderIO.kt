package at.orchaldir.ofws.utils
import at.orchaldir.ofws.model.LOAD_ORDER_FILE_NAME
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun saveLoadOrder(dataPath: String, loadOrder: List<String>) {

    logger.info { "saveLoadOrder(): path=${dataPath} loadOrder=$loadOrder" }

    save(dataPath, LOAD_ORDER_FILE_NAME, loadOrder)
}