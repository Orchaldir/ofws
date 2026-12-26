package at.orchaldir.ofws.model.utils.quantity

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlinx.serialization.Serializable

@Serializable
data class QuantityRange(
    val dice: RangeInt,
    val modifier: RangeInt,
) {
    fun validate() {
        dice.validate("dice")
        modifier.validate("modifier")
    }
}