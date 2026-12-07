package at.orchaldir.ofws.network

import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.routes.StatisticTypeRoutes
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.http.*

class StatisticTypeClient(private val httpClient: HttpClient) : ElementClient<StatisticTypeId, StatisticType> {

    override suspend fun create(): StatisticTypeId =
        httpClient.get(StatisticTypeRoutes.Create()).body()

    override suspend fun delete(type: StatisticType) = delete(type.id)

    override suspend fun delete(id: StatisticTypeId) {
        httpClient.get(StatisticTypeRoutes.Delete(id))
    }

    override suspend fun getAll(): List<StatisticType> =
        httpClient.get(StatisticTypeRoutes.GetAll()).body()

    override suspend fun update(type: StatisticType) {
        httpClient.post(StatisticTypeRoutes()) {
            contentType(ContentType.Application.Json)
            setBody(type)
        }
    }
}