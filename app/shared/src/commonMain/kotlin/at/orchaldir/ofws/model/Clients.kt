package at.orchaldir.ofws.model


import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.network.UserClient
import io.ktor.client.HttpClient


data class Clients(
    val statistic: StatisticClient,
    val statisticType: StatisticTypeClient,
    val user: UserClient,
) {

    constructor(client: HttpClient): this(
        StatisticClient(client),
        StatisticTypeClient(client),
        UserClient(client),
    )

}
