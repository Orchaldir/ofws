package at.orchaldir.ofws.utils
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun loadMods(dataPath: String): List<ModMetaData> {
    logger.info { "loadMods(): $dataPath" }

    val mod0 = ModMetaData(Name.init("Mod A"), NotEmptyString.init("a"), MODEL_VERSION)
    val mod1 = ModMetaData(Name.init("Mod B"), NotEmptyString.init("b"), MODEL_VERSION)

   return listOf(mod0, mod1)
}