package at.orchaldir.ofws.network

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.routes.rpg.StatisticRoutes
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.http.*

class StatisticClient(private val httpClient: HttpClient) : ElementClient<StatisticId, Statistic> {

    override suspend fun create(): StatisticId =
        httpClient.get(StatisticRoutes.Create()).body()

    override suspend fun delete(statistic: Statistic) = delete(statistic.id)

    override suspend fun delete(id: StatisticId) {
        httpClient.get(StatisticRoutes.Delete(id))
    }

    override suspend fun getAll(): List<Statistic> =
        httpClient.get(StatisticRoutes.GetAll()).body()

    override suspend fun update(statistic: Statistic) {
        httpClient.post(StatisticRoutes()) {
            contentType(ContentType.Application.Json)
            setBody(statistic)
        }
    }
}