package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.utils.deleteDirectory
import mu.KotlinLogging
import kotlin.io.path.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.div

private val logger = KotlinLogging.logger {}

fun clearMergedData(dataPath: String) {
    val mergedDataPath = Path(dataPath) / MERGED_DATA_FOLDER

    logger.info { "clearMergedData(): path=${mergedDataPath.absolutePathString()}" }

    deleteDirectory(mergedDataPath.toFile())
}

