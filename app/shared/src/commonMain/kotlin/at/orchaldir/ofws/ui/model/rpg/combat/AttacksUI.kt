package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.*
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.utils.doNothing

fun alternativeLabel(index: Int) = "${index + 1}.Alternative"

// show

@Composable
fun ShowAttacks(
    state: GuiState,
    attacks: Attacks,
    label: String = "Attacks",
): Unit = ShowDetails(label) {
    Field("Type", attacks.getType())

    when (attacks) {
        is AttackAlternatives -> {
            attacks.list.withIndex().forEach { (index, alternative) ->
                ShowAttacks(state, alternative, alternativeLabel(index))
            }
        }

        is SimpleAttack -> if (attacks.count > 1) {
            SpacedRow {
                Text("${attacks.count} x ")
                ShowMeleeAttack(state, attacks.attack)
            }
        } else {
            ShowMeleeAttack(state, attacks.attack)
        }

        UndefinedAttacks -> doNothing()
    }
}

@Composable
fun DisplayAttacks(
    state: GuiState,
    attacks: Attacks,
) = SpacedRow {
    InternalAttacks(state, attacks)
}

@Composable
private fun InternalAttacks(
    state: GuiState,
    attacks: Attacks,
): Unit = when (attacks) {
    is AttackAlternatives -> attacks.list.withIndex().forEach { (index, alternate) ->
        if (index > 0) {
            Text("or")
        }
        InternalAttacks(state, alternate)
    }

    is SimpleAttack -> if (attacks.count > 1) {
        ShowInt(attacks.count)
        Text("x")
        DisplayMeleeAttack(state, attacks.attack)
    } else {
        DisplayMeleeAttack(state, attacks.attack)
    }

    UndefinedAttacks -> doNothing()
}

// edit

@Composable
fun EditAttacks(
    state: GuiState,
    attacks: Attacks,
    label: String = "Attacks",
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
            else -> MeleeAttack.init("Attack")
        }
        mutableStateOf(value)
    }
    var alternatives by remember {
        val value = when (attacks) {
            is AttackAlternatives -> attacks.list
            else -> listOf(SimpleAttack(), SimpleAttack())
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
    val alternateRange = RangeInt(2, 10)

    EditDetails(label) {
        SelectValue(AttacksType.entries, type) {
            type = it
            update()
        }

        when (type) {
            AttacksType.Alternatives -> EditList(
                alternatives,
                alternateRange,
                {
                    alternatives = it
                    update()
                },
                {
                    SimpleAttack()
                },
            ) { index, alternative, updateAlternative ->
                EditAttacks(state, alternative, alternativeLabel(index)) {
                    updateAlternative(it)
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

