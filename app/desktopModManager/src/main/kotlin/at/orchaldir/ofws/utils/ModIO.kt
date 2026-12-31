package at.orchaldir.ofws.utils
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.model.getModsPath
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import mu.KotlinLogging
import java.io.File

private val logger = KotlinLogging.logger {}

fun loadMods(dataPath: String): List<ModMetaData> {
    val modsPath = getModsPath(dataPath)

    logger.info { "loadMods(): path=$modsPath" }

    val mods = File(modsPath)
        .listFiles()
        //?.filter { it.isDirectory }
        ?.map { it.name }
        .orEmpty()

    logger.info { "loadMods(): mods=$mods" }

    val mod0 = ModMetaData(Name.init("Mod A"), NotEmptyString.init("a"), MODEL_VERSION)
    val mod1 = ModMetaData(Name.init("Mod B"), NotEmptyString.init("b"), MODEL_VERSION)

   return listOf(mod0, mod1)
}