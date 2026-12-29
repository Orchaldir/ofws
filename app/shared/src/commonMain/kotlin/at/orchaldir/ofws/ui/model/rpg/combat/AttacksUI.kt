package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.*
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.utils.doNothing

// show

@Composable
fun ShowAttacks(
    state: GuiState,
    attacks: Attacks,
): Unit = ShowDetails("Attacks") {
    Field("Type", attacks.getType())

    when (attacks) {
        is AttackAlternatives -> {
            attacks.list.forEach {
                ShowAttacks(state, it)
            }
        }
        is SimpleAttack -> SpacedRow {
            Text(attacks.count.toString())
            ShowMeleeAttack(state, attacks.attack)
        }
        UndefinedAttacks -> doNothing()
    }
}

// edit

@Composable
fun EditAttacks(
    state: GuiState,
    attacks: Attacks,
    onChange: (Attacks) -> Unit,
) {
    var type by remember { mutableStateOf(attacks.getType()) }
    var count by remember {
        val value = when (attacks) {
            is SimpleAttack -> attacks.count
            else -> 1
        }
        mutableStateOf(value)
    }
    var attack by remember {
        val value = when (attacks) {
            is SimpleAttack -> attacks.attack
            else -> MeleeAttack("Attack")
        }
        mutableStateOf(value)
    }
    var alternatives by remember {
        val value = when (attacks) {
            is AttackAlternatives -> attacks.list
            else -> emptyList()
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            AttacksType.Alternatives -> AttackAlternatives(alternatives)
            AttacksType.Simple -> SimpleAttack(attack, count)
            AttacksType.Undefined -> UndefinedAttacks
        }

        onChange(data)
    }
    val countRange = RangeInt(1, 100)

    EditDetails("Attacks") {
        SelectValue(AttacksType.entries, type) {
            type = it
            update()
        }

        when (type) {
            AttacksType.Alternatives -> EditList(
                alternatives,
                countRange,
                {
                    alternatives = it
                    update()
                },
                {
                    SimpleAttack()
                },
            ) { a, updateAttack ->
                EditAttacks(state, a) {
                    updateAttack(it)
                }
            }
            AttacksType.Simple -> {
                SelectInt(count, "Count", countRange) {
                    count = it
                    update()
                }
                EditMeleeAttack(state, attack) {
                    attack = it
                    update()
                }
            }
            AttacksType.Undefined -> doNothing()
        }
    }
}

