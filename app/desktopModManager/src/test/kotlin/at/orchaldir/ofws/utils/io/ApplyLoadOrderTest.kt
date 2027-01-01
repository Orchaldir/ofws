package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.utils.mod.ID_0
import at.orchaldir.ofws.utils.mod.calculateElementDiff
import at.orchaldir.ofws.utils.mod.emptyElement
import kotlinx.serialization.json.*
import java.nio.file.Files
import kotlin.io.path.absolutePathString
import kotlin.io.path.div
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse


class ApplyLoadOrderTest {

    private val testDirectory = "testData"
    private val loadOrder2 = listOf("A", "B")

    @Test
    fun `Fails if data directory doesn't exist`() {
        fail(testDirectory, loadOrder2)
    }

    @Test
    fun `Fails if merged directory already exist`() {
        val tempDirectory = Files.createTempDirectory(testDirectory)
        (tempDirectory / MERGED_DATA_FOLDER).toFile().mkdir()

        fail(tempDirectory.absolutePathString(), loadOrder2)
    }

    private fun fail(dataPath: String, loadOrder: List<String>) {
        assertFalse(applyLoadOrder(dataPath, loadOrder, setOf("Test")))
    }

}