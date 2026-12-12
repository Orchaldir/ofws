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

    suspend fun update(type: String): GuiState = when (type) {
        STATISTIC_TYPE -> update(type, clients.statistic)
        STATISTIC_TYPE_TYPE -> update(type, clients.statisticType)
        USER_TYPE -> update(type, clients.user)
        else -> throw IllegalArgumentException("Unknown type $type")
    }

    private suspend fun <ID : Id, ELEMENT : Element<ID>> update(
        type: String,
        client: ElementClient<ID, ELEMENT>,
    ): GuiState {
        val list = client.getAll()
        val storage = Storage(list, type)
        val newElements = elements.updateStorage(storage)

        return copy(elements = newElements)
    }

}
