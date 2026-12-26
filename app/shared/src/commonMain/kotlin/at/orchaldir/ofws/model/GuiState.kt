package at.orchaldir.ofws.model


import at.orchaldir.ofws.model.character.CHARACTER_TEMPLATE
import at.orchaldir.ofws.model.rpg.combat.DAMAGE_TYPE
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.user.USER
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.*
import io.ktor.client.*


data class GuiState(
    val clients: Clients,
    val navigator: Navigator,
    private var elements: ElementState = ElementState(),
) {

    constructor(client: HttpClient, navigator: Navigator) : this(Clients(client), navigator)

    fun elements() = elements

    suspend fun updateAll() = update(ELEMENTS)

    suspend fun <ID : Id, ELEMENT : Element<ID>> update(element: ELEMENT) =
        update(element.id())

    suspend fun <ID : Id> update(id: ID) =
        update(id.type())

    suspend fun update(vararg types: String) = update(types.toList())

    suspend fun update(types: Collection<String>) {
        types.forEach {
            elements = updateElements(it, elements)
        }
    }

    private suspend fun updateElements(type: String, oldElements: ElementState): ElementState = when (type) {
        CHARACTER_TEMPLATE -> updateElements(type, clients.characterTemplate, oldElements)
        DAMAGE_TYPE -> updateElements(type, clients.damageType, oldElements)
        STATISTIC -> updateElements(type, clients.statistic, oldElements)
        STATISTIC_TYPE -> updateElements(type, clients.statisticType, oldElements)
        USER -> updateElements(type, clients.user, oldElements)
        else -> throw IllegalArgumentException("Unknown type $type")
    }

}

private suspend fun <ID : Id, ELEMENT : Element<ID>> updateElements(
    type: String,
    client: ElementClient<ID, ELEMENT>,
    oldElements: ElementState,
): ElementState {
    val list = client.getAll()
    val storage = Storage(list, type)

    return oldElements.updateStorage(storage)
}
