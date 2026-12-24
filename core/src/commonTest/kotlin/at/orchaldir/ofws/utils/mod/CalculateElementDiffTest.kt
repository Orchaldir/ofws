package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import kotlin.test.Test
import kotlin.test.assertEquals


class CalculateElementDiffTest {

    @Test
    fun `The difference between 2 empty elements is an empty mod`() {
        assert(emptyElement, emptyElement, null)
    }

    @Test
    fun `Element is unchanged`() {
        assert(element0, element0, null)
        assert(element1, element1, null)
    }

    @Test
    fun `Add a field`() {
        assert(emptyElement, element0, diff0)
    }

    @Test
    fun `Add another field`() {
        assert(element0, elementWithBothKeys, diff1)
        assert(element1, elementWithBothKeys, diff0)
    }

    private fun assert(old: JsonObject, new: JsonObject, diff: JsonObject?) {
        assertEquals(diff, calculateElementDiff(old, new))
    }

}