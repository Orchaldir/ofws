package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.test.Test
import kotlin.test.assertEquals


class MergeElementsTest {

    private val id = "i_0"
    private val emptyElement = buildJsonObject {
        put(ID_KEY, id)
    }
    private val element = buildJsonObject {
        put(ID_KEY, id)
        put("a", 42)
    }
    private val otherKey = buildJsonObject {
        put(ID_KEY, id)
        put("b", 100)
    }
    private val otherValue = buildJsonObject {
        put(ID_KEY, id)
        put("a", 200)
    }
    private val bothKeys = buildJsonObject {
        put(ID_KEY, id)
        put("a", 42)
        put("b", 100)
    }

    @Test
    fun `Merge empty elements`() {
        assertMerge(emptyElement, emptyElement, emptyElement)
    }

    @Test
    fun `Merge a element with an empty element`() {
        assertMerge(element, emptyElement, element)
        assertMerge(emptyElement, element, element)
    }

    @Test
    fun `Merge 2 elements with different keys`() {
        assertMerge(element, otherKey, bothKeys)
        assertMerge(otherKey, element, bothKeys)
    }

    @Test
    fun `Overwrite a value`() {
        assertMerge(element, otherValue, otherValue)
        assertMerge(otherValue, element, element)
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, mergeElements(base, update))
    }
}