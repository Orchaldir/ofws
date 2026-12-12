package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId

val ELEMENTS =
    setOf(
        STATISTIC_TYPE,
        STATISTIC_TYPE_TYPE,
        USER_TYPE,
    )

data class StorageState(
    val storageMap: Map<String, Storage<*, *>> = emptyMap(),
) {
    constructor(storage: Storage<*, *>) : this(mapOf(storage.getType() to storage))

    constructor(storageList: List<Storage<*, *>>) : this(storageList.associateBy { it.getType() })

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

    fun removeStorage(type: String): StorageState {
        val newMap = storageMap.toMutableMap()
        newMap.remove(type)

        return copy(storageMap = newMap)
    }

    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(element: ELEMENT) = updateStorage(Storage(element))
    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(elements: List<ELEMENT>) = updateStorage(Storage(elements))

    fun updateStorage(storage: Storage<*, *>): StorageState {
        val newMap = storageMap.toMutableMap()
        newMap[storage.getType()] = storage

        return copy(storageMap = newMap)
    }

    fun updateStorage(storages: Collection<Storage<*, *>>): StorageState {
        val newMap = storageMap.toMutableMap()

        storages.forEach {
            newMap[it.getType()] = it
        }

        return copy(storageMap = newMap)
    }

    fun validate() {
        require(ELEMENTS.size == storageMap.size) { "Wrong number element storages!" }
    }
}

fun createStorage(type: String) = when (type) {
    STATISTIC_TYPE -> Storage<StatisticId, Statistic>(type)
    STATISTIC_TYPE_TYPE -> Storage<StatisticTypeId, StatisticType>(type)
    USER_TYPE -> Storage<UserId, User>(type)
    else -> throw IllegalArgumentException("Unknown type $type")
}
