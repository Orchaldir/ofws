package at.orchaldir.ofws.model


import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.user.USER
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.ELEMENTS
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import io.ktor.client.*


data class GuiState(
    val clients: Clients,
    private var elements: ElementState = ElementState(),
) {

    constructor(client: HttpClient): this(Clients(client))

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
