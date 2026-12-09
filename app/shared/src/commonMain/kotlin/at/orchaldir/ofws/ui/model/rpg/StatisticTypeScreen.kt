package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.utils.nameWithSpaces
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

@Composable
fun StatisticTypeScreen(
    client: HttpClient,
    onDetails: (StatisticType) -> Unit,
    onEdit: (StatisticType) -> Unit,
) {
    val userClient = remember { StatisticTypeClient(client) }

    ElementScreen(
        userClient,
        onDetails,
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { Text(it.name.text) },
        )
    }
}