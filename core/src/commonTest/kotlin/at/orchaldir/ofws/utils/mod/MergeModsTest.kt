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

    private val TEST_VERSION = 1

    @Test
    fun `Merge no mods`() {
        val result = buildJsonObject {
            put(VERSION_KEY, TEST_VERSION)
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        assertEquals(result, mergeMods(TEST_VERSION, emptyList()))
    }

    @Test
    fun `File is not a json object`() {
        val data = JsonPrimitive("test")

        assertIllegalArgument("Mod 'A' is not a json object!") {
            mergeMods(TEST_VERSION, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Missing version`() {
        val data = buildJsonObject {
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        assertIllegalState("Mod 'A' has no version!") {
            mergeMods(TEST_VERSION, listOf(ModFile("A", data)))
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
            mergeMods(TEST_VERSION, listOf(ModFile("A", data)))
        }
    }

    @Test
    fun `Missing elements`() {
        val data = buildJsonObject {
            put(VERSION_KEY, TEST_VERSION)
        }

        assertIllegalState("Mod 'A' has no elements!") {
            mergeMods(TEST_VERSION, listOf(ModFile("A", data)))
        }
    }
}