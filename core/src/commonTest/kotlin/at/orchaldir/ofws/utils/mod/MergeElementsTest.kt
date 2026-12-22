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
        assertMerge(element, emptyElement, element)
        assertMerge(emptyElement, element, element)
    }

    @Test
    fun `Merge 2 elements with different keys`() {
        assertMerge(element, otherKey, bothKeys)
        assertMerge(otherKey, element, bothKeys)
    }

    @Test
    fun `Primitives overwrite each other`() {
        assertMerge(element, otherValue, otherValue)
        assertMerge(otherValue, element, element)
    }

    @Test
    fun `Lists overwrite each other`() {
        assertMerge(list0, list1, list1)
        assertMerge(list1, list0, list0)
    }

    @Test
    fun `Objects are merged`() {
        assertMerge(recursive, recursiveOtherKey, recursiveBothKeys)
        assertMerge(recursiveOtherKey, recursive, recursiveBothKeys)
    }

    @Test
    fun `Cannot overwrite an object with a primitive`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not an object!") {
            merge(recursive, element)
        }
    }

    @Test
    fun `Cannot overwrite a list with a primitive`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not a list!") {
            merge(list0, element)
        }
    }

    @Test
    fun `Cannot overwrite a primitive with an object`() {
        assertIllegalState("Json element 'a' of element 'e_0' of mod 'mod0' is not a primitive!") {
            merge(element, recursive)
        }
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, merge(base, update))
    }

    private fun merge(base: JsonObject, update: JsonObject) =
        mergeElements(MOD_NAME_0, ELEMENT_NAME_0, base, update)
}