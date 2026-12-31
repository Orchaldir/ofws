package at.orchaldir.ofws.utils
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.MODS_FOLDER
import at.orchaldir.ofws.model.MOD_FILE
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import mu.KotlinLogging
import java.io.File
import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.div
import kotlin.io.path.isDirectory

private val logger = KotlinLogging.logger {}

fun loadMods(dataPath: String): List<ModMetaData> {
    val modsPath = Path(dataPath) / MODS_FOLDER

    logger.info { "loadMods(): path=${modsPath.absolutePathString()}" }

    val mods = Files.newDirectoryStream(modsPath)
        .use { it.filter { it.isDirectory() } }
        .toList()

    logger.info { "loadMods(): mods=$mods" }

    return mods.map { path ->
        load<ModMetaData>((path / MOD_FILE).toFile())
    }
}