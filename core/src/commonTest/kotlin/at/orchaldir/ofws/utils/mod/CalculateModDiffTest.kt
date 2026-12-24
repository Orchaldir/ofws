package at.orchaldir.ofws.utils.mod

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.assertIllegalState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import kotlin.test.Test
import kotlin.test.assertEquals


class CalculateModDiffTest {

    @Test
    fun `The difference between 2 empty mods is an empty mod`() {
        assert(emptyMod, emptyMod, emptyMod)
    }

    @Test
    fun `Cannot calculate the difference of 2 mods with different version!`() {
        val otherVersion = buildJsonObject {
            put(VERSION_KEY, 99)
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        fail(emptyMod, otherVersion, "Cannot calculate the difference of 2 mods with different version!")
    }

    @Test
    fun `The difference between an empty mod & a mod is the mod`() {
        assert(emptyMod, modWith0, modWith0)
    }

    fun assert(old: JsonObject, new: JsonObject, diff: JsonObject) {
        assertEquals(diff, calculateModDiff(old, new))
    }

    fun fail(old: JsonObject, new: JsonObject, message: String) {
        assertIllegalArgument(message) {
            calculateModDiff(old, new)
        }
    }

    fun calculateModDiff(old: JsonObject, new: JsonObject): JsonObject {
        val oldFile = ModFile("old", old)
        val newFile = ModFile("new", new)

        return calculateModDiff(oldFile, newFile)
    }

}