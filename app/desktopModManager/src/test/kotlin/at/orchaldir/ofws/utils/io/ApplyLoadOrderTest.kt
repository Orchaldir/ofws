package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.assertIllegalState
import at.orchaldir.ofws.assertIllegalStateRegex
import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.utils.mod.calculateModDiff
import kotlinx.serialization.json.JsonObject
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.div
import kotlin.test.Test
import kotlin.test.assertFalse


class ApplyLoadOrderTest {

    private val testDirectoryName = "testData"
    private val loadOrder2 = listOf("A", "B")

    @Test
    fun `Fails if data directory doesn't exist`() {
        fail(testDirectoryName, loadOrder2, "Couldn't create merged directory (.*?)merged!")
    }

    @Test
    fun `Fails if merged directory already exist`() {
        val testDirectory = createTestDirectory()
        (testDirectory / MERGED_DATA_FOLDER).toFile().mkdir()

        fail(
            testDirectory.absolutePathString(),
            loadOrder2,
            "Merged directory (.*?)merged already exists!"
        )
    }

    @Test
    fun `Fails if the mods don't exist`() {
        val testDirectory = createTestDirectory()

        fail(
            testDirectory.absolutePathString(),
            loadOrder2,
            "Couldn't load element type 'Test' for mod 'A'!"
        )
    }

    private fun createTestDirectory() = Files.createTempDirectory(testDirectoryName)

    private fun fail(dataPath: String, loadOrder: List<String>, message: String) {
        assertIllegalStateRegex(message) {
            applyLoadOrder(dataPath, loadOrder, setOf("Test"))
        }
    }

}