package at.orchaldir.ofws.model


import at.orchaldir.ofws.network.CharacterTemplateClient
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.network.UserClient
import io.ktor.client.*


data class Clients(
    val characterTemplate: CharacterTemplateClient,
    val statistic: StatisticClient,
    val statisticType: StatisticTypeClient,
    val user: UserClient,
) {

    constructor(client: HttpClient) : this(
        CharacterTemplateClient(client),
        StatisticClient(client),
        StatisticTypeClient(client),
        UserClient(client),
    )

}
