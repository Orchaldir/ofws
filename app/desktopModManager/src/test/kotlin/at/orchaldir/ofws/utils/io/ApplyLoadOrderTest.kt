package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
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
        fail(testDirectoryName, loadOrder2)
    }

    @Test
    fun `Fails if merged directory already exist`() {
        val testDirectory = createTestDirectory()
        (testDirectory / MERGED_DATA_FOLDER).toFile().mkdir()

        fail(testDirectory.absolutePathString(), loadOrder2)
    }

    private fun createTestDirectory() = Files.createTempDirectory(testDirectoryName)

    private fun fail(dataPath: String, loadOrder: List<String>) {
        assertFalse(applyLoadOrder(dataPath, loadOrder, setOf("Test")))
    }

}