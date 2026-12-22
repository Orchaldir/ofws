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
    private val element0 = buildJsonObject {
        put(ID_KEY, id)
        put("a", 42)
    }
    private val element1 = buildJsonObject {
        put(ID_KEY, id)
        put("b", 100)
    }

    @Test
    fun `Merge empty elements`() {
        assertMerge(emptyElement, emptyElement, emptyElement)
    }

    @Test
    fun `Merge a element with an empty element`() {
        assertMerge(element0, emptyElement, element0)
        assertMerge(emptyElement, element0, element0)
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, mergeElements(base, update))
    }
}