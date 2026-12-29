package at.orchaldir.ofws.model.character

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.*
import at.orchaldir.ofws.model.rpg.combat.Damage
import at.orchaldir.ofws.model.rpg.combat.MeleeAttack
import at.orchaldir.ofws.model.rpg.combat.SimpleAttack
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class CharacterTemplateValidateTest {
    private val attribute0 = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val type0 = StatisticType(STATISTIC_TYPE_ID_0)
    private val state = ServerState(
        listOf(
            Storage(attribute0),
            Storage(type0),
        )
    )

    @Test
    fun `A valid template`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 5))
        val lookup = UniqueStatblock(statblock)
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = lookup)

        template.validate(state)
    }

    @Test
    fun `Validate the statblock`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_UNKNOWN to 5))
        val lookup = UniqueStatblock(statblock)
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = lookup)

        assertIllegalArgument("Requires unknown Statistic test_99!") { template.validate(state) }
    }

    @Test
    fun `Cannot use an unknown statistic in an attack`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_UNKNOWN), DAMAGE_TYPE_ID_0)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, attacks = attacks)
        val newState = state.update {
            it.updateStorage(template)
        }

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            template.validate(newState)
        }
    }

    @Test
    fun `Cannot lookup statblock from itself`() {
        val lookup = UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0)
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = lookup)
        val newState = state.update {
            it.updateStorage(template)
        }

        assertIllegalArgument("Character Templates are based one each other: [test_0, test_0]") {
            template.validate(newState)
        }
    }

    @Test
    fun `Cannot form a dependency circle`() {
        val template0 = create(CHARACTER_TEMPLATE_ID_0, CHARACTER_TEMPLATE_ID_2)
        val template1 = create(CHARACTER_TEMPLATE_ID_1, CHARACTER_TEMPLATE_ID_0)
        val template2 = create(CHARACTER_TEMPLATE_ID_2, CHARACTER_TEMPLATE_ID_1)
        val newState = state.update {
            it.updateStorage(listOf(template0, template1, template2))
        }

        assertIllegalArgument("Character Templates are based one each other: [test_0, test_2, test_1, test_0]") {
            template0.validate(newState)
        }
    }

    private fun create(id: CharacterTemplateId, modify: CharacterTemplateId) = CharacterTemplate(
        id,
        statblock = ModifyStatblockOfTemplate(modify),
    )
}