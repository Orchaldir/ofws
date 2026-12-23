package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.utils.*
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticUsageTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)

    @Test
    fun `Test an unused statistic`() {
        val state = ElementState(Storage(statistic))

        assertUsage<StatisticId, Statistic>(state, statistic)
    }

    @Test
    fun `A statistic used by another statistic via statistic lookup`() {
        val other = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_0))
        val state = ElementState(Storage(listOf(statistic, other)))

        assertUsage(state, statistic, other)
    }

    @Test
    fun `A statistic used by another statistic via number lookup`() {
        val other = createStatistic(STATISTIC_ID_1, NumberLookup(STATISTIC_ID_0))
        val state = ElementState(Storage(listOf(statistic, other)))

        assertUsage(state, statistic, other)
    }

    @Test
    fun `A statistic used by a character template`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 5))
        val lookup = UniqueStatblock(statblock)
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = lookup)
        val state = ElementState(listOf(Storage(template), Storage(statistic)))

        assertUsage(state, statistic, template)
    }

    private fun <ID : Id, ELEMENT : Element<ID>> assertUsage(
        state: ElementState,
        statistic: Statistic,
        blockingElement: ELEMENT? = null,
    ) {
        assertEquals(
            ElementUsage(STATISTIC_ID_0).addElement(blockingElement),
            statistic.getUsage(state),
        )
    }

}