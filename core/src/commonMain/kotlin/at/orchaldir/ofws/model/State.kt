package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE_TYPE
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementValidationException
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage

val ELEMENTS =
    setOf(
        STATISTIC_TYPE,
        STATISTIC_TYPE_TYPE,
        USER_TYPE,
    )

const val DEFAULT_PATH = "data/current"
const val DEFAULT_MOD_NAME = "unknown"

data class State(
    val storageMap: Map<String, Storage<*, *>> = emptyMap(),
    val path: String = DEFAULT_PATH,
    val modName: String = DEFAULT_MOD_NAME,
) {
    constructor(
        storage: Storage<*, *>,
        path: String = DEFAULT_PATH,
        modName: String = DEFAULT_MOD_NAME,
    ) : this(mapOf(storage.getType() to storage), path, modName)

    constructor(
        storageList: List<Storage<*, *>>,
        path: String = DEFAULT_PATH,
        modName: String = DEFAULT_MOD_NAME,
    ) : this(storageList.associateBy { it.getType() }, path, modName)

    fun getStatisticStorage() = getStorage<StatisticId, Statistic>(STATISTIC_TYPE)
    fun getStatisticTypeStorage() = getStorage<StatisticTypeId, StatisticType>(STATISTIC_TYPE_TYPE)
    fun getUserStorage() = getStorage<UserId, User>(USER_TYPE)

    fun <ID : Id, ELEMENT : Element<ID>> getStorage(id: ID) = getStorage<ID, ELEMENT>(id.type())

    private fun <ID : Id, ELEMENT : Element<ID>> getStorage(type: String): Storage<ID, ELEMENT> {
        val storage = storageMap[type]

        if (storage != null) {
            @Suppress("UNCHECKED_CAST")
            return storage as Storage<ID, ELEMENT>
        }

        @Suppress("UNCHECKED_CAST")
        return createStorage(type) as Storage<ID, ELEMENT>
    }

    fun <ID : Id> removeStorage(id: ID) = removeStorage(id.type())

    fun removeStorage(type: String): State {
        val newMap = storageMap.toMutableMap()
        newMap.remove(type)

        return copy(storageMap = newMap)
    }

    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(element: ELEMENT) = updateStorage(Storage(element))
    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(elements: List<ELEMENT>) = updateStorage(Storage(elements))

    fun updateStorage(storage: Storage<*, *>): State {
        val newMap = storageMap.toMutableMap()
        newMap[storage.getType()] = storage

        return copy(storageMap = newMap)
    }

    fun updateStorage(storages: Collection<Storage<*, *>>): State {
        val newMap = storageMap.toMutableMap()

        storages.forEach {
            newMap[it.getType()] = it
        }

        return copy(storageMap = newMap)
    }

    fun validate() {
        require(ELEMENTS.size == storageMap.size) { "Wrong number element storages!" }

        storageMap.entries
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
