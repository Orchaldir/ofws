package at.orchaldir.ofws.model.utils.quantity

import kotlin.test.Test
import kotlin.test.assertEquals


class QuantityTest {

    private val standardType = DieType.D6
    private val otherType = DieType.D20

    // input
    private val fixedNumber = FixedNumber(42)
    private val diceWithStandardType = Dice(30, standardType, 10)
    private val diceWithOtherType = Dice(300, otherType, 100)
    private val mixed = MixedDice(mapOf(standardType to 4000, otherType to 3000), 1000)

    // results
    private val notRandomPlusDice = Dice(300, otherType, 142)
    private val notRandomPlusMixed = MixedDice(mixed.dice, 1042)
    private val dicePlusMixed = MixedDice(mapOf(standardType to 4000, otherType to 3300), 1100)


    @Test
    fun `Add a fixed number to a fixed number`() {
        assertEquals(FixedNumber(84), fixedNumber.addNumber(fixedNumber))
    }

    @Test
    fun `Add dice to a fixed number`() {
        assertEquals(notRandomPlusDice, fixedNumber.addNumber(diceWithOtherType))
    }

    @Test
    fun `Add mixed dice to a fixed number`() {
        assertEquals(notRandomPlusMixed, fixedNumber.addNumber(mixed))
    }


    @Test
    fun `Add a fixed number to dice`() {
        assertEquals(notRandomPlusDice, diceWithOtherType.addNumber(fixedNumber))
    }

    @Test
    fun `Add dice with same type to dice`() {
        assertEquals(Dice(600, otherType, 200), diceWithOtherType.addNumber(diceWithOtherType))
    }

    @Test
    fun `Add dice with other type to dice`() {
        val expected = MixedDice(mapOf(standardType to 30, otherType to 300), 110)

        assertEquals(expected, diceWithOtherType.addNumber(diceWithStandardType))
    }

    @Test
    fun `Add mixed dice to dice`() {
        assertEquals(dicePlusMixed, diceWithOtherType.addNumber(mixed))
    }


    @Test
    fun `Add a fixed number to mixed dice`() {
        assertEquals(notRandomPlusMixed, mixed.addNumber(fixedNumber))
    }

    @Test
    fun `Add dice to mixed dice`() {
        assertEquals(dicePlusMixed, mixed.addNumber(diceWithOtherType))
    }

    @Test
    fun `Add mixed dice to mixed dice`() {
        val input = MixedDice(mapOf(standardType to 500, DieType.D100 to 50), 5)
        val result = MixedDice(mapOf(standardType to 4500, otherType to 3000, DieType.D100 to 50), 1005)

        assertEquals(result, mixed.addNumber(input))
    }

    @Test
    fun `Display a fixed number with plus`() {
        display(FixedNumber(6), true, "+6")
        display(FixedNumber(-5), true, "-5")
    }

    @Test
    fun `Display a fixed number without plus`() {
        display(FixedNumber(6), false, "6")
        display(FixedNumber(-5), false, "-5")
    }

    @Test
    fun `Display dice with plus`() {
        display(Dice(3, DieType.D6, 2), true, "+3d6+2")
        display(Dice(-3, DieType.D6, 2), true, "-3d6+2")
    }

    @Test
    fun `Display dice without plus`() {
        display(Dice(3, DieType.D6, 2), false, "3d6+2")
        display(Dice(-3, DieType.D6, 2), false, "-3d6+2")
    }

    @Test
    fun `Display mixed dice`() {
        val dice = MixedDice(mapOf(DieType.D6 to 2, DieType.D10 to 3), -1)

        display(dice, true, "+3d10+2d6-1")
        display(dice, false, "3d10+2d6-1")
    }

    private fun display(number: Quantity, showPlus: Boolean, result: String) {
        assertEquals(result, number.display(showPlus))
    }

}