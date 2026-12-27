package at.orchaldir.ofws.model.utils.quantity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class QuantityType {
    Fixed,
    Dice,
    MixedDice,
}

@Serializable
sealed class Quantity {

    fun add(other: Quantity): Quantity = when (this) {
        is FixedNumber -> addNumber(other)
        is Dice -> addNumber(other)
        is MixedDice -> addNumber(other)
    }

    fun getType() = when (this) {
        is FixedNumber -> QuantityType.Fixed
        is Dice -> QuantityType.Dice
        is MixedDice -> QuantityType.MixedDice
    }

    fun display(showPlus: Boolean, dieSymbol: String = "d"): String = when (this) {
        is FixedNumber -> display(number, showPlus)
        is Dice -> display(dice, modifier, showPlus, type.display(dieSymbol))
        is MixedDice -> displayMixedDice(dieSymbol)
    }
}

@Serializable
@SerialName("Not")
data class FixedNumber(
    val number: Int,
) : Quantity() {

    fun addNumber(other: Quantity) = when (other) {
        is FixedNumber -> FixedNumber(number + other.number)
        is Dice -> other.copy(modifier = number + other.modifier)
        is MixedDice -> other.copy(modifier = number + other.modifier)
    }

}

@Serializable
@SerialName("Dice")
data class Dice(
    val dice: Int = 0,
    val type: DieType = DieType.D6,
    val modifier: Int = 0,
) : Quantity() {

    fun addNumber(other: Quantity) = when (other) {
        is FixedNumber -> copy(modifier = other.number + modifier)
        is Dice -> if (type == other.type) {
            Dice(dice + other.dice, type, modifier + other.modifier)
        } else {
            MixedDice(
                mapOf(
                    type to dice,
                    other.type to other.dice,
                ),
                modifier + other.modifier,
            )
        }

        is MixedDice -> other.add(dice, type, modifier)
    }
}

@Serializable
@SerialName("MixedDice")
data class MixedDice(
    val dice: Map<DieType, Int>,
    val modifier: Int = 0,
) : Quantity() {

    fun addNumber(other: Quantity) = when (other) {
        is FixedNumber -> copy(modifier = other.number + modifier)
        is Dice -> add(other.dice, other.type, other.modifier)
        is MixedDice -> {
            val combined = other.dice.toMutableMap()

            dice.forEach { (type, number) ->
                combined[type] = number + (combined[type] ?: 0)
            }

            MixedDice(
                combined,
                modifier + other.modifier,
            )
        }
    }

    fun add(otherDice: Int, otherType: DieType, otherModifier: Int): MixedDice {
        val defaultDice = dice[otherType] ?: 0

        return MixedDice(
            dice + mapOf(otherType to defaultDice + otherDice),
            modifier + otherModifier,
        )
    }

    fun displayMixedDice(dieSymbol: String = "d", showPlus: Boolean = false): String {
        var string = ""
        var isFirst = !showPlus

        dice.entries
            .sortedByDescending { it.key }
            .forEach { (type, number) ->
                if (isFirst) {
                    isFirst = false
                } else if (number > 0) {
                    string += "+"
                }

                string += display(number, 0, showPlus, type.display(dieSymbol))
            }

        return string + display(0, modifier, showPlus)
    }

}
