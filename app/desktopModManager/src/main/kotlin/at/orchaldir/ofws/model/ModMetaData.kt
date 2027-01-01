package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import kotlinx.serialization.Serializable

@Serializable
data class ModMetaData(
    val name: Name,
    val short: NotEmptyString,
    val modelVersion: Int,
) {

    fun isValid() = modelVersion == MODEL_VERSION

}
