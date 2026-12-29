package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertElementUsage
import at.orchaldir.ofws.assertNoElementUsage
import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.DAMAGE_TYPE_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.combat.Damage
import at.orchaldir.ofws.model.rpg.combat.MeleeAttack
import at.orchaldir.ofws.model.rpg.combat.SimpleAttack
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

        assertNoElementUsage(state, statistic)
    }

    @Test
    fun `A statistic used by another statistic via statistic lookup`() {
        val other = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_0))
        val state = ElementState(Storage(listOf(statistic, other)))

        assertElementUsage(state, statistic, other)
    }

    @Test
    fun `A statistic used by another statistic via number lookup`() {
        val other = createStatistic(STATISTIC_ID_1, NumberLookup(STATISTIC_ID_0))
        val state = ElementState(Storage(listOf(statistic, other)))

        assertElementUsage(state, statistic, other)
    }

    @Test
    fun `A statistic used by a character template's attack`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_0), DAMAGE_TYPE_ID_0)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, attacks = attacks)
        val state = ElementState(Storage(template))

        assertElementUsage(state, statistic, template)
    }

    @Test
    fun `A statistic used by a character template's statblock`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 5))
        val lookup = UniqueStatblock(statblock)
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = lookup)
        val state = ElementState(listOf(Storage(template), Storage(statistic)))

        assertElementUsage(state, statistic, template)
    }

}