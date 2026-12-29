package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.assertElementUsage
import at.orchaldir.ofws.assertNoElementUsage
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.DAMAGE_TYPE_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class DamageTypeUsageTest {
    private val damageType = DamageType(DAMAGE_TYPE_ID_0)

    @Test
    fun `Test an unused damage type`() {
        val state = ElementState(Storage(damageType))

        assertNoElementUsage(state, damageType)
    }

    @Test
    fun `A damage type used by a character template's attack`() {
        val damage = Damage(FixedNumber(1), DAMAGE_TYPE_ID_0)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, attacks = attacks)
        val state = ElementState(Storage(template))

        assertElementUsage(state, damageType, template)
    }

}