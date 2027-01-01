package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.utils.mod.ID_0
import at.orchaldir.ofws.utils.mod.calculateElementDiff
import at.orchaldir.ofws.utils.mod.emptyElement
import kotlinx.serialization.json.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse


class ApplyLoadOrderTest {

    private val loadOrder2 = listOf("A", "B")

    @Test
    fun `Fails if data directory doesn't exist`() {
        fail("data", loadOrder2)
    }

    private fun fail(dataPath: String, loadOrder: List<String>) {
        assertFalse(applyLoadOrder(dataPath, loadOrder, setOf("Test")))
    }

}