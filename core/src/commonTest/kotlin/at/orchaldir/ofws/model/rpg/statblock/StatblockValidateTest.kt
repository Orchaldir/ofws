package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals
import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.DivisionOfValues
import at.orchaldir.ofws.model.rpg.statistic.ProductOfValues
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValue
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.SumOfValues

class StatblockValidateTest {

    private val attribute0 = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val state = ServerState(Storage(attribute0))

    @Test
    fun `Validate a known statistic`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 5))

        statblock.validate(state)
    }

    @Test
    fun `Validate an unknown statistic`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_UNKNOWN to 5))

        assertIllegalArgument("Requires unknown Statistic test_99!") { statblock.validate(state) }
    }
}