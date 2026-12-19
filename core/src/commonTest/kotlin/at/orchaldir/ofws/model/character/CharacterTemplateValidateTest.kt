package at.orchaldir.ofws.model.character

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.*
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.model.rpg.statistic.ProductOfValues
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.SumOfValues
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class CharacterTemplateValidateTest {
    private val attribute0 = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val state = ServerState(Storage(attribute0))

    @Test
    fun `A valid template`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 5))
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = statblock)

        template.validate(state)
    }

    @Test
    fun `Validate an unknown statistic`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_UNKNOWN to 5))
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = statblock)

        assertIllegalArgument("Requires unknown Statistic test_99!") { template.validate(state) }
    }
}