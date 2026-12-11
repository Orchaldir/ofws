package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun StatisticTypeEditor(
    client: HttpClient,
    type: StatisticType,
    onBack: () -> Unit,
) {
    val typeClient = remember { StatisticTypeClient(client) }
    val scope = rememberCoroutineScope()

    ElementEditor(
        type,
        { name ->
            scope.launch {
                val newType = StatisticType(
                    type.id,
                    name,
                )

                typeClient.update(newType)

                onBack()
            }
        },
        onBack,
    )
}