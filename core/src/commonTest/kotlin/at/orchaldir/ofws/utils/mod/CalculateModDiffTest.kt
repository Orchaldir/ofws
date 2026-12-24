package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.JsonObject
import kotlin.test.Test
import kotlin.test.assertEquals


class CalculateModDiffTest {

    @Test
    fun `The difference between 2 empty mods is an empty mod`() {
        assert(emptyMod, emptyMod, emptyMod)
    }

    fun assert(old: JsonObject, new: JsonObject, diff: JsonObject) {
        val oldFile = ModFile("old", old)
        val newFile = ModFile("new", new)

        assertEquals(diff, calculateModDiff(oldFile, newFile))
    }

}