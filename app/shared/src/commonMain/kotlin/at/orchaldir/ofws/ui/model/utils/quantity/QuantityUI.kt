package at.orchaldir.ofws.ui.model.utils.quantity

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.utils.quantity.Dice
import at.orchaldir.ofws.model.utils.quantity.DieType
import at.orchaldir.ofws.model.utils.quantity.Constant
import at.orchaldir.ofws.model.utils.quantity.MixedDice
import at.orchaldir.ofws.model.utils.quantity.Quantity
import at.orchaldir.ofws.model.utils.quantity.QuantityRange
import at.orchaldir.ofws.model.utils.quantity.QuantityType
import at.orchaldir.ofws.ui.utils.EditDetails
import at.orchaldir.ofws.ui.utils.EditMap
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SelectOptionalInt
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.utils.doNothing

// display

@Composable
fun DisplayQuantity(
    quantity: Quantity,
    showPlus: Boolean,
) {
    val text = quantity.display(showPlus)

    Text(text)
}

// edit

@Composable
fun EditQuantity(
    quantity: Quantity,
    label: String,
    range: QuantityRange,
    onChange: (Quantity) -> Unit,
) {
    var type by remember { mutableStateOf(quantity.getType()) }
    var dice by remember {
        val value = when (quantity) {
            is Dice -> quantity.dice
            is Constant -> 0
            is MixedDice -> 0
        }
        mutableStateOf(value)
    }
    var dieType by remember {
        val value = when (quantity) {
            is Dice -> quantity.type
            else -> DieType.D6
        }
        mutableStateOf(value)
    }
    var number by remember {
        val value = when (quantity) {
            is Dice -> quantity.modifier
            is Constant -> quantity.number
            is MixedDice -> quantity.modifier
        }
        mutableStateOf(value)
    }
    var mixedDies by remember {
        val value = when (quantity) {
            is MixedDice -> quantity.dice
            else -> emptyMap()
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            QuantityType.Constant -> Constant(number)
            QuantityType.Dice -> Dice(dice, dieType, number)
            QuantityType.MixedDice -> MixedDice(mixedDies, number)
        }

        onChange(data)
    }

    EditDetails(label) {
        SelectValue(QuantityType.entries, type) {
            type = it
            update()
        }

        when (type) {
            QuantityType.Constant -> doNothing()
            QuantityType.Dice -> {
                SelectInt(
                    dice,
                    "Dice",
                    range.dice,
                ) {
                    dice = it

                    update()
                }
                SelectValue(DieType.entries, dieType) {
                    dieType = it

                    update()
                }
            }
            QuantityType.MixedDice -> {
                DisplayQuantity(MixedDice(mixedDies, number), false)
                EditMap(
                    DieType.entries,
                    mixedDies,
                    1,
                    {
                        mixedDies = it

                        update()
                    }
                ) { dieNumber, updateDieNumber ->
                    SelectOptionalInt(dieNumber, null, range.dice) {
                        updateDieNumber(it)
                    }
                }
            }
        }

        SelectInt(
            number,
            "Modifier",
            range.modifier,
        ) {
            number = it

            update()
        }
    }
}
