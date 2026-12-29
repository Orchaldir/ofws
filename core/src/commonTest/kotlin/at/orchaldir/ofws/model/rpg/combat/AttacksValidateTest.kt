package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.*
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class AttacksValidateTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val type = DamageType(DAMAGE_TYPE_ID_0)
    private val state = ServerState(
        listOf(
            Storage(statistic),
            Storage(type),
        )
    )

    @Test
    fun `Valid attacks`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_0), DAMAGE_TYPE_ID_0)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))

        attacks.validate(state)
    }

    @Test
    fun `Cannot use an unknown statistic for the damage amount`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_UNKNOWN), DAMAGE_TYPE_ID_0)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            attacks.validate(state)
        }
    }

    @Test
    fun `Cannot use an unknown damage type`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_0), DAMAGE_TYPE_ID_UNKNOWN)
        val attacks = SimpleAttack(MeleeAttack(effect = damage))

        assertIllegalArgument("Requires unknown Damage Type test_99!") {
            attacks.validate(state)
        }
    }

    @Test
    fun `Count of simple attacks must be greater 0`() {
        val damage = Damage(StatisticLookup(STATISTIC_ID_0), DAMAGE_TYPE_ID_0)
        val attack = MeleeAttack(effect = damage)

        (-1..0).forEach { count ->
            val attacks = SimpleAttack(attack, count)

            assertIllegalArgument("Count of simple attacks must be greater 0!") {
                attacks.validate(state)
            }
        }
    }
}