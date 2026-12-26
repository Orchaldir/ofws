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

}