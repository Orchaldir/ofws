package at.orchaldir.ofws.network

import at.orchaldir.ofws.model.rpg.combat.DamageType
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.routes.DamageTypeRoutes
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.http.*

class DamageTypeClient(private val httpClient: HttpClient) : ElementClient<DamageTypeId, DamageType> {

    override suspend fun create(): DamageTypeId =
        httpClient.get(DamageTypeRoutes.Create()).body()

    override suspend fun delete(type: DamageType) = delete(type.id)

    override suspend fun delete(id: DamageTypeId) {
        httpClient.get(DamageTypeRoutes.Delete(id))
    }

    override suspend fun getAll(): List<DamageType> =
        httpClient.get(DamageTypeRoutes.GetAll()).body()

    override suspend fun update(type: DamageType) {
        httpClient.post(DamageTypeRoutes()) {
            contentType(ContentType.Application.Json)
            setBody(type)
        }
    }
}