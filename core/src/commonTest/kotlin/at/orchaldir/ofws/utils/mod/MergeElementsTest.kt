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

    @Test
    fun `Merge empty elements`() {
        assertMerge(emptyElement, emptyElement, emptyElement)
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, mergeElements(base, update))
    }
}