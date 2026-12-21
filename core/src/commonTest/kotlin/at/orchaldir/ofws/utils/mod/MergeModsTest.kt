package at.orchaldir.ofws.utils.mod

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
            // Adds a simple key-value pair to the JsonObject
            put(VERSION_KEY, TEST_VERSION)
            // Adds a nested JsonObject under the owner key
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        assertEquals(result, mergeMods(TEST_VERSION, emptyList()))
    }
}