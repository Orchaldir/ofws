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
        assert(emptyMod, noElementsMod, emptyMod)
        assert(noElementsMod, emptyMod, emptyMod)
        assert(noElementsMod, noElementsMod, emptyMod)
    }

    @Test
    fun `Same element`() {
        assert(modWith0, modWith0, emptyMod)
    }

    @Test
    fun `Adding the first element`() {
        assert(emptyMod, modWith0, modWith0)
    }

    @Test
    fun `Adding the another element`() {
        assert(modWith0, modWith01, modWith1)
    }

    @Test
    fun `Removing the last element`() {
        assert(modWith0, emptyMod, modRemoving0)
    }

    @Test
    fun `Removing an element`() {
        assert(modWith01, modWith1, modRemoving0)
    }

    @Test
    fun `Changing an element`() {
        val diff = buildJsonObject {
            put(VERSION_KEY, TEST_VERSION)
            putJsonObject(ELEMENTS_KEY) {
                put(ID_0, changed0)
            }
        }

        assert(modWith0, modWithAlternate0, diff)
    }

    @Test
    fun `Cannot calculate the difference of 2 mods with different version!`() {
        val otherVersion = buildJsonObject {
            put(VERSION_KEY, 99)
            putJsonObject(ELEMENTS_KEY) {
            }
        }

        fail(emptyMod, otherVersion, "Cannot calculate the difference with different versions!")
    }

    @Test
    fun `New element is not an object`() {
        val invalid = buildJsonObject {
            put(VERSION_KEY, TEST_VERSION)
            putJsonObject(ELEMENTS_KEY) {
                put(ID_0, "Wrong")
            }
        }

        fail(emptyMod, invalid, "Element 'i_0' of the new state is not a json object!")
    }

    @Test
    fun `Old element is not an object`() {
        val invalid = buildJsonObject {
            put(VERSION_KEY, TEST_VERSION)
            putJsonObject(ELEMENTS_KEY) {
                put(ID_0, "Wrong")
            }
        }

        fail(invalid, modWith0, "Element 'i_0' of the old state is not a json object!")
    }

    private fun assert(old: JsonObject, new: JsonObject, diff: JsonObject) {
        assertEquals(diff, calculateModDiff(old, new))
    }

    private fun fail(old: JsonObject, new: JsonObject, message: String) {
        assertIllegalArgument(message) {
            calculateModDiff(old, new)
        }
    }

}