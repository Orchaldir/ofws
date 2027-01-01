package at.orchaldir.ofws.utils.io

import java.nio.file.Files
import kotlin.io.path.absolutePathString
import kotlin.test.Test
import kotlin.test.assertEquals

class LoadOrderTest {

    private val loadOrder = listOf("A", "B", "C")

    @Test
    fun `Saving & loading the load order`() {
        val testDirectory = Files.createTempDirectory("test")

        saveLoadOrder(testDirectory.absolutePathString(), loadOrder)

        assertEquals(loadOrder, loadLoadOrder(testDirectory.absolutePathString()))
    }

}