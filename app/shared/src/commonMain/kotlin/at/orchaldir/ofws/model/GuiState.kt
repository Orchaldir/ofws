package at.orchaldir.ofws.model


import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE_TYPE
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import io.ktor.client.*


data class GuiState(
    val clients: Clients,
    val elements: ElementState = ElementState(),
) {

    constructor(client: HttpClient): this(Clients(client))

    suspend fun update(types: Set<String>): GuiState {
        var newElements = elements

        types.forEach {
            newElements = updateElements(it, newElements)
        }

        return copy(elements = newElements)
    }

    suspend fun update(type: String) = copy(elements = updateElements(type, elements))

    private suspend fun updateElements(type: String, oldElements: ElementState): ElementState = when (type) {
        STATISTIC_TYPE -> updateElements(type, clients.statistic, oldElements)
        STATISTIC_TYPE_TYPE -> updateElements(type, clients.statisticType, oldElements)
        USER_TYPE -> updateElements(type, clients.user, oldElements)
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
