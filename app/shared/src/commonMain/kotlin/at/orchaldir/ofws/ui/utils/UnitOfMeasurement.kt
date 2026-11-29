package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.localize
import at.orchaldir.ofws.model.utils.*
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import at.orchaldir.ofws.utils.SelectNotEmptyString
import at.orchaldir.ofws.utils.SelectValue
import at.orchaldir.ofws.utils.ShowDetails
import at.orchaldir.ofws.utils.doNothing
import com.hyperether.resources.pluralStringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.unit_of_measurement

// display

@Composable
fun DisplayUnitOfMeasurement(
    unit: UnitOfMeasurement?,
    showUnitless: Boolean = true,
) {
    if (unit != null) {
        val localization = unit.getType().localize()

        when (unit) {
            is PrefixedUnit -> Text("$localization='${unit.prefix.text}'")
            is SuffixedUnit -> Text("$localization='${unit.suffix.text}'")
            Unitless -> if (showUnitless) {
                Text("Unitless")
            }
        }
    }
}

// edit

// edit

@Composable
fun EditUnitOfMeasurement(
    unit: UnitOfMeasurement,
    label: String = pluralStringResource(Res.plurals.unit_of_measurement, 1),
    onChange: (UnitOfMeasurement) -> Unit,
) {
    var type by remember { mutableStateOf(unit.getType()) }
    var text by remember {
        val value = when (unit) {
            is PrefixedUnit -> unit.prefix
            is SuffixedUnit -> unit.suffix
            Unitless -> NotEmptyString.init("?")
        }
        mutableStateOf(value)
    }
    val update: () -> Unit = {
        val data = when (type) {
            UnitOfMeasurementType.Prefix -> PrefixedUnit(text)
            UnitOfMeasurementType.Suffix -> SuffixedUnit(text)
            UnitOfMeasurementType.Unitless -> Unitless
        }

        onChange(data)
    }

    ShowDetails(label) {
        SelectValue(
            UnitOfMeasurementType.entries,
            type,
            { it.localize() },
        ) {
            type = it
            update()
        }

        when (type) {
            UnitOfMeasurementType.Prefix, UnitOfMeasurementType.Suffix -> SelectNotEmptyString(
                type.localize(),
                text,
            ) {
                text = it
                update()
            }

            UnitOfMeasurementType.Unitless -> doNothing()
        }
    }
}
