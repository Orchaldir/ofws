package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlin.test.Test
import kotlin.test.assertEquals



class MergeElementsTest {

    private val modName = "mod0"
    private val elementName = "e_0"
    private val id = "i_0"
    private val key0 = "a"
    private val key1 = "b"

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
        put(key0, element)
    }
    private val recursiveOtherKey = buildJsonObject {
        put(ID_KEY, id)
        put(key0, otherKey)
    }
    private val recursiveBothKeys = buildJsonObject {
        put(ID_KEY, id)
        put(key0, bothKeys)
    }
    private val list0 = buildJsonObject {
        put(ID_KEY, id)
        putJsonArray(key0) {
            add("a")
            add("b")
            add("c")
        }
    }
    private val list1 = buildJsonObject {
        put(ID_KEY, id)
        putJsonArray(key0) {
            add("x")
            add("y")
            add("z")
        }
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
        mergeElements(modName, elementName, base, update)
}