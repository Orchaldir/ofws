package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticDeleteTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val state = ServerState(
        listOf(
            Storage(statistic),
        )
    )

    @Test
    fun `Can delete a unused statistic`() {
        assertEquals(DeleteResult(STATISTIC_ID_0), statistic.canDelete(state))
    }

    @Test
    fun `Cannot delete a statistic used by another`() {
        val other = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_0))
        val newState = state.updateStorage(other)

        failCanDelete(newState, statistic, STATISTIC_ID_1)
    }

    private fun <ID : Id> failCanDelete(state: ServerState, statistic: Statistic, blockingId: ID) {
        assertEquals(DeleteResult(STATISTIC_ID_0).addId(blockingId), statistic.canDelete(state))
    }

}