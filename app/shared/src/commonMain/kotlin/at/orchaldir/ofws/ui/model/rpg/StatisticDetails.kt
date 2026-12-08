package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.ui.utils.ElementDetails
import io.ktor.client.*

@Composable
fun StatisticDetails(
    client: HttpClient,
    statistic: Statistic,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
) {
    ElementDetails(
        statistic,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {

    }
}