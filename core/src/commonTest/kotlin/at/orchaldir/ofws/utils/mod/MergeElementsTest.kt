package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlin.test.Test
import kotlin.test.assertEquals

class MergeElementsTest {

    @Test
    fun `Merge empty elements`() {
        assertMerge(emptyElement, emptyElement, emptyElement)
    }

    @Test
    fun `Merge a element with an empty element`() {
        assertMerge(element0, emptyElement, element0)
        assertMerge(emptyElement, element0, element0)
    }

    @Test
    fun `Merge 2 elements with different keys`() {
        assertMerge(element0, elementWithOtherKey, elementWithBothKeys)
        assertMerge(elementWithOtherKey, element0, elementWithBothKeys)
    }

    @Test
    fun `Primitives overwrite each other`() {
        assertMerge(element0, elementWithOtherValue, elementWithOtherValue)
        assertMerge(elementWithOtherValue, element0, element0)
    }

    @Test
    fun `Lists overwrite each other`() {
        assertMerge(elementWithList0, elementWithList1, elementWithList1)
        assertMerge(elementWithList1, elementWithList0, elementWithList0)
    }

    @Test
    fun `Objects are merged`() {
        assertMerge(recursive, recursiveOtherKey, recursiveBothKeys)
        assertMerge(recursiveOtherKey, recursive, recursiveBothKeys)
    }

    @Test
    fun `Cannot overwrite an object with a primitive`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not an object!") {
            merge(recursive, element0)
        }
    }

    @Test
    fun `Cannot overwrite a list with a primitive`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not a list!") {
            merge(elementWithList0, element0)
        }
    }

    @Test
    fun `Cannot overwrite a primitive with an object`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not a primitive!") {
            merge(element0, recursive)
        }
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, merge(base, update))
    }

    private fun merge(base: JsonObject, update: JsonObject) =
        mergeElements(MOD_NAME_0, ELEMENT_NAME_0, base, update)
}