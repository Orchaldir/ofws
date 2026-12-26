package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.DAMAGE_TYPE_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.USER_ID_0
import at.orchaldir.ofws.model.character.CHARACTER_TEMPLATE
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DAMAGE_TYPE
import at.orchaldir.ofws.model.rpg.combat.DamageType
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.user.USER
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId

val IDS = setOf(
    CHARACTER_TEMPLATE_ID_0,
    DAMAGE_TYPE_ID_0,
    STATISTIC_ID_0,
    STATISTIC_TYPE_ID_0,
    USER_ID_0,
)
val ELEMENTS = IDS.map { it.type() }

data class ElementState(
    val storageMap: Map<String, Storage<*, *>> = emptyMap(),
) {
    constructor(storage: Storage<*, *>) : this(mapOf(storage.getType() to storage))

    constructor(storageList: List<Storage<*, *>>) : this(storageList.associateBy { it.getType() })

    fun getCharacterTemplateStorage() = getStorage<CharacterTemplateId, CharacterTemplate>(CHARACTER_TEMPLATE)
    fun getDamageTypeStorage() = getStorage<DamageTypeId, DamageType>(DAMAGE_TYPE)
    fun getStatisticStorage() = getStorage<StatisticId, Statistic>(STATISTIC)
    fun getStatisticTypeStorage() = getStorage<StatisticTypeId, StatisticType>(STATISTIC_TYPE)
    fun getUserStorage() = getStorage<UserId, User>(USER)

    fun <ID : Id, ELEMENT : Element<ID>> getStorage(id: ID) = getStorage<ID, ELEMENT>(id.type())
    fun <ID : Id, ELEMENT : Element<ID>> getOptionalStorage(id: ID?): Storage<ID, Element<ID>>? =
        getStorage(id ?: return null)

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

    fun removeStorage(type: String): ElementState {
        val newMap = storageMap.toMutableMap()
        newMap.remove(type)

        return copy(storageMap = newMap)
    }

    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(element: ELEMENT) = updateStorage(Storage(element))
    fun <ID : Id, ELEMENT : Element<ID>> updateStorage(elements: List<ELEMENT>) = updateStorage(Storage(elements))

    fun updateStorage(storage: Storage<*, *>): ElementState {
        val newMap = storageMap.toMutableMap()
        newMap[storage.getType()] = storage

        return copy(storageMap = newMap)
    }

    fun updateStorage(storages: Collection<Storage<*, *>>): ElementState {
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
    CHARACTER_TEMPLATE -> Storage<CharacterTemplateId, CharacterTemplate>(type)
    DAMAGE_TYPE -> Storage<DamageTypeId, DamageType>(type)
    STATISTIC -> Storage<StatisticId, Statistic>(type)
    STATISTIC_TYPE -> Storage<StatisticTypeId, StatisticType>(type)
    USER -> Storage<UserId, User>(type)
    else -> throw IllegalArgumentException("Unknown type $type")
}
