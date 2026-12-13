package at.orchaldir.ofws.model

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
    constructor(storage: Storage<*, *>) : this(ElementState(storage))
    constructor(storageList: List<Storage<*, *>>) : this(ElementState(storageList))

    fun update(update: (ElementState) -> ElementState) =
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
