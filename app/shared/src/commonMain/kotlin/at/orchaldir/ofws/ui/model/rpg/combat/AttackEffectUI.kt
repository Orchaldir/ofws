package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.DAMAGE_TYPE_ID_UNKNOWN
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.AttackEffect
import at.orchaldir.ofws.model.rpg.combat.AttackEffectType
import at.orchaldir.ofws.model.rpg.combat.Damage
import at.orchaldir.ofws.model.rpg.combat.MeleeAttack
import at.orchaldir.ofws.model.rpg.combat.UndefinedAttackEffect
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.ui.model.rpg.statistic.DisplayStatisticBasedValue
import at.orchaldir.ofws.ui.model.rpg.statistic.EditStatisticBasedValue
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.utils.doNothing

// show

@Composable
fun ShowAttackEffect(
    state: GuiState,
    effect: AttackEffect,
) = Field("Attack Effect") {
    DisplayAttackEffect(state, effect)
}

@Composable
fun DisplayAttackEffect(
    state: GuiState,
    effect: AttackEffect,
    showUndefined: Boolean = true,
) = when (effect) {
    is Damage -> SpacedRow {
        DisplayStatisticBasedValue(state, effect.amount)
        ElementDetailsLink(state, effect.damageType)
    }
    UndefinedAttackEffect -> {
        val text = if (showUndefined) {
            "Undefined"
        } else {
            ""
        }

        Text(text)
    }
}

// edit

@Composable
fun EditAttackEffect(
    state: GuiState,
    effect: AttackEffect,
    onChange: (AttackEffect) -> Unit,
) {
    var type by remember { mutableStateOf(effect.getType()) }
    var amount by remember {
        val value = when (effect) {
            is Damage -> effect.amount
            UndefinedAttackEffect -> FixedNumber(1)
        }
        mutableStateOf(value)
    }
    var damageType by remember {
        val value = when (effect) {
            is Damage -> effect.damageType
            UndefinedAttackEffect -> DAMAGE_TYPE_ID_UNKNOWN
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            AttackEffectType.Damage -> Damage(amount, damageType)
            AttackEffectType.Undefined -> UndefinedAttackEffect
        }

        onChange(data)
    }

    EditDetails("Attack Effect") {
        SelectValue(AttackEffectType.entries, type) {
            type = it
            update()
        }

        when (type) {
            AttackEffectType.Damage -> {
                EditStatisticBasedValue(
                    state,
                    amount,
                    "Damage Amount",
                ) {
                    amount = it
                    update()
                }
                SelectElement(
                    state,
                    damageType,
                ) {
                    damageType = it
                    update()
                }
            }
            AttackEffectType.Undefined -> doNothing()
        }
    }
}

