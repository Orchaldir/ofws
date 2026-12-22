package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.test.Test
import kotlin.test.assertEquals



class MergeElementsTest {

    private val modName = "mod0"
    private val elementName = "e_0"
    private val id = "i_0"
    private val key0 = "a"
    private val key1 = "b"
    private val recursiveKey = "r"

    private val emptyElement = buildJsonObject {
        put(ID_KEY, id)
    }
    private val element = buildJsonObject {
        put(ID_KEY, id)
        put(key0, 42)
    }
    private val otherKey = buildJsonObject {
        put(ID_KEY, id)
        put(key1, 100)
    }
    private val otherValue = buildJsonObject {
        put(ID_KEY, id)
        put(key0, 200)
    }
    private val bothKeys = buildJsonObject {
        put(ID_KEY, id)
        put(key0, 42)
        put(key1, 100)
    }
    private val recursive = buildJsonObject {
        put(ID_KEY, id)
        put(recursiveKey, element)
    }
    private val recursiveOtherKey = buildJsonObject {
        put(ID_KEY, id)
        put(recursiveKey, otherKey)
    }
    private val recursiveBothKeys = buildJsonObject {
        put(ID_KEY, id)
        put(recursiveKey, bothKeys)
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
    fun `Update overwrites a value`() {
        assertMerge(element, otherValue, otherValue)
        assertMerge(otherValue, element, element)
    }

    @Test
    fun `Merge 2 recursive elements with different keys`() {
        assertMerge(recursive, recursiveOtherKey, recursiveBothKeys)
        assertMerge(recursiveOtherKey, recursive, recursiveBothKeys)
    }

    @Test
    fun `Cannot overwrite an object with a primitive`() {
        val update = buildJsonObject {
            put(ID_KEY, id)
            put(recursiveKey, "Primitive")
        }

        assertIllegalState("Json element 'r' of element 'e_0' of mod 'mod0' is not an object!") {
            merge(recursive, update)
        }
    }

    @Test
    fun `Cannot overwrite a primitive with an object`() {
        val base = buildJsonObject {
            put(ID_KEY, id)
            put(recursiveKey, "Primitive")
        }

        assertIllegalState("Json element 'r' of element 'e_0' of mod 'mod0' is not a primitive!") {
            merge(base, recursive)
        }
    }

    private fun assertMerge(base: JsonObject, update: JsonObject, result: JsonObject) {
        assertEquals(result, merge(base, update))
    }

    private fun merge(base: JsonObject, update: JsonObject) =
        mergeElements(modName, elementName, base, update)
}