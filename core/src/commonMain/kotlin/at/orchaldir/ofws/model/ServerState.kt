package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementValidationException
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import at.orchaldir.ofws.utils.ElementState



const val DEFAULT_PATH = "data/current"
const val DEFAULT_MOD_NAME = "unknown"

data class ServerState(
    val elements: ElementState = ElementState(),
    val path: String = DEFAULT_PATH,
    val modName: String = DEFAULT_MOD_NAME,
) {

    fun updateStorageState(update: (ElementState) -> ElementState) =
        copy(elements = update(elements))

    fun validate() {
        elements.validate()

        elements.storageMap
            .forEach { (_, storage) -> validate(storage) }

    }

    private fun <ID : Id, ELEMENT : Element<ID>> validate(
        storage: Storage<ID, ELEMENT>,
    ) {
        storage.getAll().forEach {
            try {
                it.validate(this)
            } catch (e: Exception) {
                throw ElementValidationException(it.id(), e)
            }
        }
    }
}

fun createStorage(type: String) = when (type) {
    STATISTIC_TYPE -> Storage<StatisticId, Statistic>(type)
    STATISTIC_TYPE_TYPE -> Storage<StatisticTypeId, StatisticType>(type)
    USER_TYPE -> Storage<UserId, User>(type)
    else -> throw IllegalArgumentException("Unknown type $type")
}
