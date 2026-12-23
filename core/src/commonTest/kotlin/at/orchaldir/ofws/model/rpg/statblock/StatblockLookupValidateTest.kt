package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_UNKNOWN
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statistic.AbsoluteStatisticLimit
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatblockLookupValidateTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val type = StatisticType(STATISTIC_TYPE_ID_0)
    private val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)
    private val state = ServerState(listOf(
        Storage(statistic),
        Storage(template),
        Storage(type),
    ))

    @Test
    fun `Modifying a known character template`() {
        valid(ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0))
    }

    @Test
    fun `Modifying an unknown character template`() {
        invalid(
            ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_UNKNOWN),
            "Requires unknown CharacterTemplate test_99!",
        )
    }

    @Test
    fun `Modifying a known statistic`() {
        val statblock = Statblock(STATISTIC_ID_0, 5)

        valid(ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0, statblock))
    }

    @Test
    fun `Modifying an unknown statistic`() {
        val statblock = Statblock(STATISTIC_ID_UNKNOWN, 5)

        invalid(
            ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0, statblock),
            "Requires unknown Statistic test_99!",
        )
    }

    @Test
    fun `Using an known character template`() {
        valid(UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0))
    }

    @Test
    fun `Using an unknown character template`() {
        invalid(
            UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_UNKNOWN),
            "Requires unknown CharacterTemplate test_99!",
        )
    }

    @Test
    fun `Unique statblock with a known statistic`() {
        val statblock = Statblock(STATISTIC_ID_0, 5)

        valid(UniqueStatblock(statblock))
    }

    @Test
    fun `Unique statblock with an unknown statistic`() {
        val statblock = Statblock(STATISTIC_ID_UNKNOWN, 5)

        invalid(
            UniqueStatblock(statblock),
            "Requires unknown Statistic test_99!",
        )
    }

    private fun valid(lookup: StatblockLookup) {
        lookup.validate(state)
    }

    private fun invalid(lookup: StatblockLookup, message: String) {
        assertIllegalArgument(message) { lookup.validate(state) }
    }
}