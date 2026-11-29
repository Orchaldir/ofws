package at.orchaldir.ofws

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType
import at.orchaldir.ofws.model.user.UserRole
import at.orchaldir.ofws.model.utils.UnitOfMeasurementType
import com.hyperether.resources.pluralStringResource
import com.hyperether.resources.stringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.gurps_skill
import ofws.app.shared.generated.resources.prefix
import ofws.app.shared.generated.resources.role_admin
import ofws.app.shared.generated.resources.role_player
import ofws.app.shared.generated.resources.suffix
import ofws.app.shared.generated.resources.unitless
import ofws.app.shared.generated.resources.linear
import ofws.app.shared.generated.resources.undefined

@Composable
fun StatisticCostType.localize(): String {
    val key = when (this) {
        StatisticCostType.GurpsSkill -> Res.string.gurps_skill
        StatisticCostType.Linear -> Res.string.linear
        StatisticCostType.Undefined -> Res.string.undefined
    }

    return stringResource(key)
}

@Composable
fun UnitOfMeasurementType.localize(quantity: Int = 1) = when (this) {
    UnitOfMeasurementType.Prefix -> pluralStringResource(Res.plurals.prefix, quantity)
    UnitOfMeasurementType.Suffix -> pluralStringResource(Res.plurals.suffix, quantity)
    UnitOfMeasurementType.Unitless -> stringResource(Res.string.unitless)
}

@Composable
fun UserRole.localize(quantity: Int = 1): String {
    val key = when (this) {
        UserRole.Admin -> Res.plurals.role_admin
        UserRole.Player -> Res.plurals.role_player
    }

    return pluralStringResource(key, quantity)
}