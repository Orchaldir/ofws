package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatblockApplyTest {

    private val empty = Statblock()
    private val statblock0 = Statblock(STATISTIC_ID_0, 4)
    private val otherValue = Statblock(STATISTIC_ID_0, 10)
    private val sum = Statblock(STATISTIC_ID_0, 14)
    private val statblock1 = Statblock(STATISTIC_ID_1, 6)
    private val statblock01 = Statblock(mapOf(
        STATISTIC_ID_0 to 4,
        STATISTIC_ID_1 to 6,
    ))

    @Test
    fun `Empty + Empty = Empty`() {
        assertEquals(empty, empty.applyTo(empty))
    }

    @Test
    fun `Empty + Statblock = Statblock`() {
        assertEquals(statblock0, statblock0.applyTo(empty))
        assertEquals(statblock0, empty.applyTo(statblock0))
    }

    @Test
    fun `Combine 2 statblocks`() {
        assertEquals(statblock01, statblock0.applyTo(statblock1))
        assertEquals(statblock01, statblock1.applyTo(statblock0))
    }

    @Test
    fun `Overwrite value`() {
        assertEquals(sum, statblock0.applyTo(otherValue))
        assertEquals(sum, otherValue.applyTo(statblock0))
    }
}