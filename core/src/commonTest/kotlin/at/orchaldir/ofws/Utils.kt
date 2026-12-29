package at.orchaldir.ofws

import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValue
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Id
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith


inline fun <reified T : Throwable> assertFailMessage(message: String, block: () -> Unit) {
    val exception = assertFailsWith<T> { block() }
    assertEquals(message, exception.message)
}

fun assertIllegalArgument(message: String, block: () -> Unit) =
    assertFailMessage<IllegalArgumentException>(message, block)

fun assertIllegalState(message: String, block: () -> Unit) =
    assertFailMessage<IllegalStateException>(message, block)

// create

fun createStatistic(id: StatisticId, base: StatisticBasedValue) = Statistic(
    id,
    STATISTIC_TYPE_ID_0,
    base = base,
)

// usage

fun <ID : Id, ELEMENT : Element<ID>> assertNoElementUsage(
    state: ElementState,
    element: ELEMENT,
) {
    assertEquals(
        ElementUsage(element.id()),
        element.getUsage(state),
    )
}

fun <ID0 : Id, ELEMENT0 : Element<ID0>, ID1 : Id, ELEMENT1 : Element<ID1>> assertElementUsage(
    state: ElementState,
    element: ELEMENT0,
    blockingElement: ELEMENT1,
) {
    assertEquals(
        ElementUsage(element.id()).addElement(blockingElement),
        element.getUsage(state),
    )
}
