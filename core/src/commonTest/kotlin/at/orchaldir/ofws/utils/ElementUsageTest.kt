package at.orchaldir.ofws.utils

import at.orchaldir.ofws.assertFailMessage
import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.USER_ID_0
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue


class ElementUsageTest {

    private val usingElement = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val notUsed = ElementUsage(STATISTIC_TYPE_ID_0)
    private val used = ElementUsage(STATISTIC_TYPE_ID_0)
        .addElement(usingElement)

    @Test
    fun `Count elements`() {
        assertEquals(0, notUsed.countElements())
        assertEquals(1, used.countElements())
    }

    @Test
    fun `Is empty`() {
        assertTrue(notUsed.isEmpty())
        assertFalse(used.isEmpty())
    }

    @Test
    fun `Can delete element`() {
        assertTrue(notUsed.canDelete())
        assertFalse(used.canDelete())
    }

    @Test
    fun `Validate the element is deletable`() {
        notUsed.validateDeletable()
    }

    @Test
    fun `Validate the element is not deletable`() {
        assertFailMessage<CannotDeleteException>("Cannot delete StatisticType test_0 because of 1 elements!") {
            used.validateDeletable()
        }
    }
}