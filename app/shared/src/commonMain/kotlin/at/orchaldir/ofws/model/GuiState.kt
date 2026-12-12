package at.orchaldir.ofws.model


import at.orchaldir.ofws.utils.ElementState
import io.ktor.client.HttpClient


data class GuiState(
    val clients: Clients,
    val elements: ElementState = ElementState(),
) {

    constructor(client: HttpClient): this(Clients(client))

}
