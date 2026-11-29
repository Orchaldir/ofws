package at.orchaldir.ofws.ui.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.utils.Unitless
import at.orchaldir.ofws.ui.utils.EditUnitOfMeasurement
import at.orchaldir.ofws.utils.SelectValue
import com.hyperether.resources.pluralStringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.base_value
import ofws.app.shared.generated.resources.cost

// display

// edit

@Composable
fun EditStatisticData(
    statistics: List<Statistic>,
    data: StatisticData,
    onChange: (StatisticData) -> Unit,
) {
    val textBaseValue = pluralStringResource(Res.plurals.base_value, 1)
    val textCost = pluralStringResource(Res.plurals.cost, 1)
    var type by remember { mutableStateOf(data.getType()) }
    var cost by remember { mutableStateOf(data.cost()) }
    var baseValue by remember { mutableStateOf(data.baseValue()) }
    var unit by remember {
        mutableStateOf(
            when (data) {
                is DerivedAttribute -> data.unit
                else -> Unitless
            }
        )
    }
    val update: () -> Unit = {
        val data = when (type) {
            StatisticDataType.Attribute -> Attribute(
                baseValue,
                cost,
            )

            StatisticDataType.DerivedAttribute -> DerivedAttribute(
                baseValue,
                cost,
                unit,
            )

            StatisticDataType.Skill -> Skill(
                baseValue,
                cost,
            )
        }

        onChange(data)
    }

    SelectValue(StatisticDataType.entries, type) {
        type = it
        update()
    }
    EditStatisticBasedValue(statistics, baseValue, textBaseValue) {
        baseValue = it
        update()
    }
    EditStatisticCost(textCost, data.cost()) {
        cost = it
        update()
    }

    if (type == StatisticDataType.DerivedAttribute) {
        EditUnitOfMeasurement(unit) {
            unit = it
            update()
        }
    }
}