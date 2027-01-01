package at.orchaldir.ofws.utils.io

import at.orchaldir.ofws.assertIllegalStateRegex
import at.orchaldir.ofws.model.MERGED_DATA_FOLDER
import at.orchaldir.ofws.model.MODS_FOLDER
import at.orchaldir.ofws.utils.mod.modWith0
import at.orchaldir.ofws.utils.mod.modWith01
import at.orchaldir.ofws.utils.mod.modWith1
import kotlinx.serialization.json.JsonObject
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.div
import kotlin.test.Test
import kotlin.test.assertEquals


class ApplyLoadOrderTest {

    private val testDirectoryName = "testData"
    private val testElement = "Element"
    private val modA = "A"
    private val modB = "B"
    private val loadOrder2 = listOf(modA, modB)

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
            "Couldn't load element type 'Element' for mod 'A'!"
        )
    }

    @Test
    fun `Successfully applied`() {
        val testDirectory = createTestDirectory()
        createMod(testDirectory, modA, modWith0)
        createMod(testDirectory, modB, modWith1)

        applyLoadOrder(testDirectory.absolutePathString(), loadOrder2, setOf(testElement))

        val result = loadElementData(testDirectory / MERGED_DATA_FOLDER, testElement)

        assertEquals(result, modWith01)
    }

    private fun createMod(path: Path, mod: String, content: JsonObject) {
        val modPath = (path / MODS_FOLDER / mod)

        modPath.toFile().mkdirs()

        saveElementData(modPath, testElement, content)
    }

    private fun createTestDirectory() = Files.createTempDirectory(testDirectoryName)

    private fun fail(dataPath: String, loadOrder: List<String>, message: String) {
        assertIllegalStateRegex(message) {
            applyLoadOrder(dataPath, loadOrder, setOf(testElement))
        }
    }

}