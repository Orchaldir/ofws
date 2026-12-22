package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import kotlin.test.Test
import kotlin.test.assertEquals


class MergeModsTest {

    private val testVersion = 1
    private val id0 = "i_0"
    private val id1 = "i_1"
    private val element0 = buildJsonObject {
        put(ID_KEY, id0)
        put("a", 42)
    }
    private val element1 = buildJsonObject {
        put(ID_KEY, id1)
        put("b", 100)
    }
    private val emptyMod = buildJsonObject {
        put(VERSION_KEY, testVersion)
        putJsonObject(ELEMENTS_KEY) {
        }
    }
    private val modWith0 = buildJsonObject {
        put(VERSION_KEY, testVersion)
        putJsonObject(ELEMENTS_KEY) {
            put(id0, element0)
        }
    }
    private val modWith1 = buildJsonObject {
        put(VERSION_KEY, testVersion)
        putJsonObject(ELEMENTS_KEY) {
            put(id1, element1)
        }
    }
    private val modWith01 = buildJsonObject {
        put(VERSION_KEY, testVersion)
        putJsonObject(ELEMENTS_KEY) {
            put(id0, element0)
            put(id1, element1)
        }
    }

    @Test
    fun `Merge no mods`() {
         assertEquals(emptyMod, mergeMods(testVersion, emptyList()))
    }

    @Test
    fun `Merge empty mod`() {
        val mods = listOf(ModFile("A", emptyMod))

        assertEquals(emptyMod, mergeMods(testVersion, mods))
    }

    @Test
    fun `Merge a mod with 1 element`() {
        val mods = listOf(ModFile("A", modWith0))

        assertEquals(modWith0, mergeMods(testVersion, mods))
    }

    @Test
    fun `Merge 2 mods with different elements`() {
        val mods = listOf(
            ModFile("A", modWith0),
            ModFile("B", modWith1),
        )

        assertEquals(modWith01, mergeMods(testVersion, mods))
    }

    @Test
    fun `Merge 2 mods with different versions of the same element`() {
        val mod0 = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                put(id0, element)
            }
        }
        val mod1 = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                put(id0, elementWithOtherKey)
            }
        }
        val result = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                put(id0, elementWithBothKeys)
            }
        }
        val mods = listOf(
            ModFile("A", mod0),
            ModFile("B", mod1),
        )

        assertEquals(result, mergeMods(testVersion, mods))
    }

    @Test
    fun `File is not a json object`() {
        val data = JsonPrimitive("test")

        assertIllegalArgument("Mod 'A' is not a json object!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Missing version`() {
        val data = buildJsonObject {
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        assertIllegalState("Mod 'A' has no version!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Wrong version`() {
        val data = buildJsonObject {
            put(VERSION_KEY, 42)
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        assertIllegalArgument("Mod 'A' has wrong version '42'!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Missing elements`() {
        val data = buildJsonObject {
            put(VERSION_KEY, testVersion)
        }

        assertIllegalState("Mod 'A' has no elements!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Element is not a json object`() {
        val data = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                put(id0, 42)
            }
        }

        assertIllegalArgument("Element 'i_0' of mod 'A' is not a json object!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Element has no id`() {
        val data = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                putJsonObject(id0) {
                    put("a", 42)
                }
            }
        }

        assertIllegalState("Element 'i_0' of mod 'A' has no id!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Element has wrong id`() {
        val data = buildJsonObject {
            put(VERSION_KEY, testVersion)
            putJsonObject(ELEMENTS_KEY) {
                putJsonObject(id0) {
                    put(ID_KEY, "test")
                }
            }
        }

        assertIllegalArgument("Element 'i_0' of mod 'A' has wrong id 'test'!") {
            mergeMods(testVersion, listOf(ModFile("A", data)))
        }
    }
}