package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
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
        assert(emptyElement, element0, added0)
    }

    @Test
    fun `Change a primitive`() {
        assert(element0, elementWithOtherValue, changed0)
    }

    @Test
    fun `Change a list`() {
        assert(elementWithList0, elementWithList1, changedList)
    }

    @Test
    fun `Partly change a list`() {
        val list = buildJsonArray {
            add("a")
            add("b")
        }
        val new = buildJsonObject {
            put(ID_KEY, ID_0)
            put(KEY_0, list)
        }
        val diff = buildJsonObject {
            put(KEY_0, list)
        }

        assert(elementWithList0, new, diff)
    }

    @Test
    fun `Add another field`() {
        assert(element0, elementWithBothKeys, added1)
    }

    @Test
    fun `Remove the last field`() {
        assert(element0, emptyElement, removed0)
    }

    @Test
    fun `Remove a field`() {
        assert(elementWithBothKeys, element0, removed1)
    }

    @Test
    fun `Add another field to a sub object`() {
        assert(recursive, recursiveBothKeys, recursiveAdded1)
        assert(recursiveOtherKey, recursiveBothKeys, recursiveAdded0)
    }

    @Test
    fun `Remove a field from a sub object`() {
        assert(recursiveBothKeys, recursive, recursiveRemoved1)
        assert(recursiveBothKeys, recursiveOtherKey, recursiveRemoved0)
    }

    @Test
    fun `Cannot overwrite a list with something else`() {
        val invalid = buildJsonObject {
            put(ID_KEY, ID_0)
            put(KEY_0, "Not a list")
        }

        fail(elementWithList0, invalid, "Field 'a' of element 'i_0' must stay a list!")
    }

    @Test
    fun `Cannot overwrite an object with something else`() {
        val invalid = buildJsonObject {
            put(ID_KEY, ID_0)
            put(KEY_0, "Not an object")
        }

        fail(recursive, invalid, "Field 'a' of element 'i_0' must stay an object!")
    }

    @Test
    fun `Cannot overwrite a primitive with something else`() {
        val invalid = buildJsonObject {
            put(ID_KEY, ID_0)
            put(KEY_0, recursive)
        }

        fail(recursive, invalid, "Field 'a.a' of element 'i_0' must stay a primitive!")
    }

    private fun assert(old: JsonObject, new: JsonObject, diff: JsonObject?) {
        assertEquals(diff, calculateElementDiff(ID_0, old, new))
    }

    private fun fail(old: JsonObject, new: JsonObject, message: String) {
        assertIllegalState(message) {
            calculateElementDiff(ID_0, old, new)
        }
    }

}