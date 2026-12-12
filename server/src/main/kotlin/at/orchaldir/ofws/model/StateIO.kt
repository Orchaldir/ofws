package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.ELEMENTS
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.loadStorage
import at.orchaldir.ofws.utils.logger
import at.orchaldir.ofws.utils.saveStorage

fun loadState(path: String, modName: String): ServerState {
    logger.info { "Load '$path'" }

    val elements = ElementState(
        ELEMENTS.associateWith { loadStorageForType(path, modName, it) }
    )

    return ServerState(elements, path, modName)
}

fun loadStorageForType(path: String, origin: String, type: String) = when (type) {
    STATISTIC_TYPE -> loadStorage<StatisticId, Statistic>(path, StatisticId(origin, 0))
    STATISTIC_TYPE_TYPE -> loadStorage<StatisticTypeId, StatisticType>(path, StatisticTypeId(origin, 0))
    USER_TYPE -> loadStorage<UserId, User>(path, UserId(origin, 0))
    else -> throw IllegalArgumentException("Unknown type $type")
}

fun ServerState.save() {
    logger.info { "Save to $path" }

    saveStorage(path, elements.getStatisticStorage())
    saveStorage(path, elements.getStatisticTypeStorage())
    saveStorage(path, elements.getUserStorage())
}