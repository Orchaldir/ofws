package at.orchaldir.ofws.model.utils.quantity

import kotlin.test.Test
import kotlin.test.assertEquals

class DiceTest {


    @Test
    fun `Display die with default text`() {
        assertEquals("d20", DieType.D20.display())
    }


    @Test
    fun `Display die with other text`() {
        assertEquals("W20", DieType.D20.display("W"))
    }


    @Test
    fun `Display dice & modifier with showing the sign`() {
        assertEquals("+2d+6", display(2, 6, true))
        assertEquals("-3d+8", display(-3, 8, true))
        assertEquals("+2d", display(2, 0, true))
        assertEquals("-3d", display(-3, 0, true))
        assertEquals("+5", display(0, 5, true))
        assertEquals("-8", display(0, -8, true))
    }

}