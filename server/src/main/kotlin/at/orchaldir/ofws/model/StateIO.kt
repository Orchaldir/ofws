package at.orchaldir.ofws.model

import at.orchaldir.ofws.utils.logger
import at.orchaldir.ofws.utils.saveStorage

fun State.save() {
    logger.info { "Save to $path" }

    saveStorage(path, getUserStorage())
    saveStorage(path, getStatisticStorage())
}