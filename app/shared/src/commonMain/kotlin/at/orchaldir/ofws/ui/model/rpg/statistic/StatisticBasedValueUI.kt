package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.utils.Lookup
import at.orchaldir.ofws.model.utils.LookupEntry
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.model.utils.quantity.Constant
import at.orchaldir.ofws.model.utils.quantity.QuantityRange
import at.orchaldir.ofws.ui.model.utils.EditLookup
import at.orchaldir.ofws.ui.model.utils.ShowLookup
import at.orchaldir.ofws.ui.model.utils.quantity.DisplayQuantity
import at.orchaldir.ofws.ui.model.utils.quantity.EditQuantity
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn

private const val LABEL = "Base Value"

// display

@Composable
fun ShowStatisticBasedValue(
    state: GuiState,
    value: StatisticBasedValue,
) = if (value is NumberLookup) {
    ShowDetails(LABEL) {
        FieldElementDetailsLink(state, "Statistic", value.statistic)
        ShowLookup(value.lookup, LABEL)
    }
} else {
    FieldStatisticBasedValue(state, value)
}

@Composable
fun FieldStatisticBasedValue(
    state: GuiState,
    value: StatisticBasedValue,
) = Field(LABEL) {
    DisplayStatisticBasedValue(state, value)
}

@Composable
fun DisplayStatisticBasedValue(
    state: GuiState,
    value: StatisticBasedValue,
) {
    Row {
        InternalStatisticBasedValue(state, value, true)
    }
}

@Composable
private fun InternalStatisticBasedValue(
    state: GuiState,
    value: StatisticBasedValue,
    isTopLevel: Boolean = true,
) {
    when (value) {
        is DivisionOfValues -> DisplayValues(
            state,
            listOf(value.dividend, value.divisor),
            "/",
            isTopLevel,
        )

        is FixedNumber -> Text(value.number.toString())
        is FixedQuantity -> DisplayQuantity(value.quantity, false)
        is NumberLookup -> SpacedRow {
            Text("Lookup")
            ElementDetailsLink(state, value.statistic)
        }

        is ProductOfValues -> DisplayValues(
            state,
            value.values,
            "*",
            isTopLevel,
        )

        is StatisticLookup -> ElementDetailsLink(state, value.statistic)

        is SumOfValues -> DisplayValues(
            state,
            value.values,
            "+",
            isTopLevel,
        )
    }
}

@Composable
private fun Brackets(
    isTopLevel: Boolean,
    content: @Composable () -> Unit,
) {
    if (isTopLevel) {
        content()
    } else {
        Text("(")
        content()
        Text(")")
    }
}

@Composable
private fun DisplayValues(
    state: GuiState,
    values: List<StatisticBasedValue>,
    symbol: String,
    isTopLevel: Boolean,
) {
    Brackets(isTopLevel) {
        values.withIndex().forEach { (i, value) ->
            if (i > 0) {
                Text(" $symbol ")
            }
            InternalStatisticBasedValue(state, value, false)
        }
    }
}

// edit

@Composable
fun EditStatisticBasedValue(
    state: GuiState,
    value: StatisticBasedValue,
    label: String? = null,
    allowedTypes: List<StatisticBasedValueType> = StatisticBasedValueType.entries,
    onChange: (StatisticBasedValue) -> Unit,
) = EditStatisticBasedValue(
    state.elements().getStatisticStorage().getAll().toList(),
    value,
    label,
    allowedTypes,
    onChange,
)

@Composable
fun EditStatisticBasedValue(
    statistics: List<Statistic>,
    value: StatisticBasedValue,
    label: String? = null,
    allowedTypes: List<StatisticBasedValueType> = StatisticBasedValueType.entries,
    onChange: (StatisticBasedValue) -> Unit,
) {
    val defaultValue = FixedNumber(1)
    var type by remember { mutableStateOf(value.getType()) }
    var fixedNumber by remember {
        mutableStateOf(
            when (value) {
                is FixedNumber -> value.number
                else -> 0
            }
        )
    }
    var quantity by remember {
        mutableStateOf(
            when (value) {
                is FixedQuantity -> value.quantity
                else -> Constant(0)
            }
        )
    }
    var dividend by remember {
        mutableStateOf(
            when (value) {
                is DivisionOfValues -> value.dividend
                else -> defaultValue
            }
        )
    }
    var divisor by remember {
        mutableStateOf(
            when (value) {
                is DivisionOfValues -> value.divisor
                else -> defaultValue
            }
        )
    }
    var values by remember {
        mutableStateOf(
            when (value) {
                is ProductOfValues -> value.values
                is SumOfValues -> value.values
                else -> listOf(defaultValue, defaultValue)
            }
        )
    }
    var statisticId by remember {
        mutableStateOf(
            when (value) {
                is NumberLookup -> value.statistic
                is StatisticLookup -> value.statistic
                else -> statistics.firstOrNull()?.id ?: STATISTIC_ID_0
            }
        )
    }
    var lookup by remember {
        mutableStateOf(
            when (value) {
                is NumberLookup -> value.lookup
                else -> Lookup.create(0)
            }
        )
    }
    val update: () -> Unit = {
        val data = when (type) {
            StatisticBasedValueType.Division -> DivisionOfValues(dividend, divisor)
            StatisticBasedValueType.FixedNumber -> FixedNumber(fixedNumber)
            StatisticBasedValueType.FixedQuantity -> FixedQuantity(quantity)
            StatisticBasedValueType.Lookup -> NumberLookup(statisticId, lookup)
            StatisticBasedValueType.Statistic -> StatisticLookup(statisticId)
            StatisticBasedValueType.Product -> ProductOfValues(values)
            StatisticBasedValueType.Sum -> SumOfValues(values)
        }

        onChange(data)
    }
    val valueRange = RangeInt(100)
    val quantityRange = QuantityRange(valueRange, valueRange)

    EditDetails(label) {
        SelectValue(allowedTypes, type) {
            type = it
            update()
        }

        when (type) {
            StatisticBasedValueType.Division -> {
                EditStatisticBasedValue(statistics, dividend, "Dividend") {
                    dividend = it
                    update()
                }
                EditStatisticBasedValue(statistics, divisor, "Divisor") {
                    divisor = it
                    update()
                }
            }

            StatisticBasedValueType.FixedNumber -> SelectInt(
                fixedNumber,
                "Number",
                valueRange,
            ) {
                fixedNumber = it
                update()
            }

            StatisticBasedValueType.FixedQuantity -> EditQuantity(
                quantity,
                "Quantity",
                quantityRange,
            ) {
                quantity = it
                update()
            }

            StatisticBasedValueType.Lookup -> {
                SelectElement(
                    statistics,
                    statisticId,
                ) {
                    statisticId = it
                    update()
                }
                val valueColumn = GenericTableColumn<LookupEntry<Int>>(LABEL) { entry ->
                    SelectInt(
                        entry.value,
                        null,
                        valueRange,
                    ) {
                        lookup = lookup.updateValue(entry.until, it)
                        update()
                    }
                }
                EditLookup(
                    lookup,
                    valueColumn,
                    0,
                ) {
                    lookup = it
                    update()
                }
            }

            StatisticBasedValueType.Product, StatisticBasedValueType.Sum -> {
                EditList(
                    values,
                    2,
                    10,
                    { updatedList ->
                        values = updatedList
                        update()
                    },
                    {
                        defaultValue
                    },
                ) { _, entry, updateEntry ->
                    EditStatisticBasedValue(statistics, entry) { updatedEntry ->
                        updateEntry(updatedEntry)
                    }
                }
            }

            StatisticBasedValueType.Statistic -> SelectElement(
                statistics,
                statisticId,
            ) {
                statisticId = it
                update()
            }
        }
    }
}