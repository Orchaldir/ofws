package at.orchaldir.ofws.network

import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.routes.CharacterTemplateRoutes
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.http.*

class CharacterTemplateClient(private val httpClient: HttpClient) :
    ElementClient<CharacterTemplateId, CharacterTemplate> {

    override suspend fun create(): CharacterTemplateId =
        httpClient.get(CharacterTemplateRoutes.Create()).body()

    override suspend fun delete(template: CharacterTemplate) = delete(template.id)

    override suspend fun delete(id: CharacterTemplateId) {
        httpClient.get(CharacterTemplateRoutes.Delete(id))
    }

    override suspend fun getAll(): List<CharacterTemplate> =
        httpClient.get(CharacterTemplateRoutes.GetAll()).body()

    override suspend fun update(template: CharacterTemplate) {
        httpClient.post(CharacterTemplateRoutes()) {
            contentType(ContentType.Application.Json)
            setBody(template)
        }
    }
}