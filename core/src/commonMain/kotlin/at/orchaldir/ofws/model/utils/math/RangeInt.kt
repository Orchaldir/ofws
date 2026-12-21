package at.orchaldir.ofws.model.utils.math

import kotlinx.serialization.Serializable

@Serializable
data class RangeInt(
    val min: Int,
    val max: Int,
) {
    constructor(limit: Int) : this(-limit, limit)

    fun toRange() = min..max

    fun validate(label: String) {
        require(max >= min) { "$label's max must be greater or equal than its min!" }
    }

    fun validateValue(value: Int, label: String) {
        require(value >= min) { "The $label is too small!" }
        require(value <= max) { "The $label is too large!" }
    }

    fun limit(value: Int) = if (value <= min) {
        min
    } else if (value >= max) {
        max
    } else {
        value
    }

    operator fun compareTo(size: Int) = (max - min).compareTo(size)

    operator fun minus(value: Int) = RangeInt(min - value, max - value)
}