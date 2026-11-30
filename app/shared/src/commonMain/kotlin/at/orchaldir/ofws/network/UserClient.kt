package at.orchaldir.ofws.network

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.routes.UserRoutes
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.resources.*
import io.ktor.client.request.*
import io.ktor.http.*

class UserClient(private val httpClient: HttpClient): ElementClient<UserId, User> {

    override suspend fun create(): UserId =
        httpClient.get(UserRoutes.Create()).body()

    override suspend fun delete(user: User) = delete(user.id)

    override suspend fun delete(id: UserId) {
        httpClient.get(UserRoutes.Delete(id))
    }

    override suspend fun getAll(): List<User> =
        httpClient.get(UserRoutes.GetAll()).body()

    override suspend fun update(user: User) {
        httpClient.post(UserRoutes()) {
            contentType(ContentType.Application.Json)
            setBody(user)
        }
    }
}