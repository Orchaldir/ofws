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
    private val emptyMod = buildJsonObject {
        put(VERSION_KEY, testVersion)
        putJsonObject(ELEMENTS_KEY) {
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
}