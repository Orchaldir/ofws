package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.Attacks
import at.orchaldir.ofws.model.rpg.combat.MeleeAttack
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.ui.utils.Brackets
import at.orchaldir.ofws.ui.utils.EditDetails
import at.orchaldir.ofws.ui.utils.FieldText
import at.orchaldir.ofws.ui.utils.SelectText
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.ui.utils.SpacedRow

// show

@Composable
fun ShowMeleeAttack(
    state: GuiState,
    attack: MeleeAttack,
) = ShowDetails(attack.name) {
    FieldText("Type", "Melee")
    ShowAttackEffect(state, attack.effect)
}

@Composable
fun DisplayMeleeAttack(
    state: GuiState,
    attack: MeleeAttack,
) {
    ShowName(attack.name)

    Brackets(!attack.effect.isEmpty()) {
        DisplayAttackEffect(state, attack.effect, false)
    }
}

// edit

@Composable
fun EditMeleeAttack(
    state: GuiState,
    attack: MeleeAttack,
    onChange: (MeleeAttack) -> Unit,
) {
    var name by remember { mutableStateOf(attack.name.text) }
    var effect by remember { mutableStateOf(attack.effect) }
    val update: () -> Unit = {
        val data = MeleeAttack(name, effect)

        onChange(data)
    }

    EditDetails(name) {
        SelectText("Name", name) {
            name = it
            update()
        }
        FieldText("Type", "Melee")
        EditAttackEffect(state, effect) {
            effect = it
            update()
        }
    }
}

