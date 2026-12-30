package at.orchaldir.ofws.model.mod

import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import kotlinx.serialization.Serializable

@Serializable
data class ModMetaData(
    val name: Name,
    val short: NotEmptyString,
)
