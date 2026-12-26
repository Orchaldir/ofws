package at.orchaldir.ofws

import at.orchaldir.ofws.action.LoadDataAction
import at.orchaldir.ofws.action.REDUCER
import at.orchaldir.ofws.model.DEFAULT_PATH
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.routes.configureCharacterTemplateRouting
import at.orchaldir.ofws.routes.configureDamageTypeRouting
import at.orchaldir.ofws.routes.configureStatisticRouting
import at.orchaldir.ofws.routes.configureStatisticTypeRouting
import at.orchaldir.ofws.routes.configureUserRouting
import at.orchaldir.ofws.utils.redux.DefaultStore
import at.orchaldir.ofws.utils.redux.middleware.LogAction
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.resources.*
import kotlinx.serialization.json.Json

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install()

    val store = DefaultStore(ServerState(), REDUCER, listOf(LogAction()))

    store.dispatch(LoadDataAction(DEFAULT_PATH))

    configureCharacterTemplateRouting(store)
    configureDamageTypeRouting(store)
    configureStatisticRouting(store)
    configureStatisticTypeRouting(store)
    configureUserRouting(store)
}

private fun Application.install() {
    install(ContentNegotiation) {
        json(
            Json {
                classDiscriminator = "#type"
            }
        )
    }
    install(CORS) {
        allowHeader(HttpHeaders.ContentType)
        allowMethod(HttpMethod.Delete)
        anyHost()
    }
    install(Resources)
}