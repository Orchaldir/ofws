package at.orchaldir.ofws.ui.model.character

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowName
import com.mamon.tablekmp.model.TableColumn

@Composable
fun CharacterTemplateScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.characterTemplate,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it) },
        )
    }
}