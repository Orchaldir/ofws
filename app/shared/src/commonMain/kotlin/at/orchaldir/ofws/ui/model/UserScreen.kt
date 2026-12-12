package at.orchaldir.ofws.ui.model

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.user.USER
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.utils.nameWithSpaces
import com.mamon.tablekmp.model.TableColumn

@Composable
fun UserScreen(
    state: GuiState,
    onEdit: (UserId) -> Unit,
) {
    LaunchedEffect(Unit) {
        state.update(USER)
    }

    ElementScreen(
        state,
        state.clients.user,
        {},
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it) },
            TableColumn("Role") { Text(it.role.nameWithSpaces()) },
        )
    }
}