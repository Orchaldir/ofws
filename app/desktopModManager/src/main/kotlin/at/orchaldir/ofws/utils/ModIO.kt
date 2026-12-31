package at.orchaldir.ofws.utils
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.MODS_FOLDER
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

    val mod0 = ModMetaData(Name.init("Mod A"), NotEmptyString.init("a"), MODEL_VERSION)
    val mod1 = ModMetaData(Name.init("Mod B"), NotEmptyString.init("b"), MODEL_VERSION)

   return listOf(mod0, mod1)
}