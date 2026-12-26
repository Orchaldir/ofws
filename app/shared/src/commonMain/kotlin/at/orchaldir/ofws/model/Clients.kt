package at.orchaldir.ofws.model


import at.orchaldir.ofws.network.*
import io.ktor.client.*


data class Clients(
    val characterTemplate: CharacterTemplateClient,
    val damageType: DamageTypeClient,
    val statistic: StatisticClient,
    val statisticType: StatisticTypeClient,
    val user: UserClient,
) {

    constructor(client: HttpClient) : this(
        CharacterTemplateClient(client),
        DamageTypeClient(client),
        StatisticClient(client),
        StatisticTypeClient(client),
        UserClient(client),
    )

}
