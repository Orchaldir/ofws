package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.JSON_FILE_TYPE
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.createJsonFileName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import mu.KotlinLogging
import java.io.File
import java.nio.file.Path

val logger = KotlinLogging.logger {}

val prettyJson = Json {
    classDiscriminator = "#type"
    prettyPrint = true
    prettyPrintIndent = " "
}

@Serializable
data class StorageIO<I, E>(val version: Int, val elements: Map<I, E>)

// save

inline fun <reified ID : Id, reified ELEMENT : Element<ID>> saveStorage(
    path: String,
    storage: Storage<ID, ELEMENT>,
) {
    val data = StorageIO(MODEL_VERSION, storage.getMap())

    save(path, storage.getType(), data)
}

inline fun <reified T> save(
    path: String,
    name: String,
    data: T,
) {
    logger.info { "save(): $name" }

    File("$path/$name.$JSON_FILE_TYPE").writeText(prettyJson.encodeToString(data))
}

// load

inline fun <reified ID : Id, reified ELEMENT : Element<ID>> loadStorage(
    path: String,
    zero: ID,
): Storage<ID, ELEMENT> {
    val data = load<StorageIO<ID, ELEMENT>>(path, zero.type())

    if (data.elements.isEmpty()) {
        return Storage(zero)
    }

    return Storage(data.elements.values.toList(), zero)
}

inline fun <reified T> load(
    path: Path,
    name: String,
) = load<T>(File(createJsonFileName("$path/$name")))

inline fun <reified T> load(
    path: String,
    name: String,
) = load<T>(File("$path/$name.json"))

inline fun <reified T> load(file: File): T {
    logger.info { "load(): ${file.absolutePath}" }

    return prettyJson.decodeFromString<T>(file.readText())
}

// delete

fun deleteDirectory(directory: File) {
    if (directory.exists() && directory.isDirectory) {
        directory.listFiles()?.forEach { file ->
            if (file.isDirectory) {
                deleteDirectory(file)
            } else if (!file.delete()) {
                logger.warn { "deleteDirectory(): Couldn't file directory ${file.absolutePath}!" }
            }
        }
        if (!directory.delete()) {
            logger.warn { "deleteDirectory(): Couldn't delete directory ${directory.absolutePath}!" }
        }
    } else {
        logger.warn { "deleteDirectory(): ${directory.absolutePath} is not a directory!" }
    }
}