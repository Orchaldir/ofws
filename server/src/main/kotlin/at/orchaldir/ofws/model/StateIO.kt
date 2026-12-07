package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE_TYPE
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.USER_TYPE
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.loadStorage
import at.orchaldir.ofws.utils.logger
import at.orchaldir.ofws.utils.saveStorage

fun loadState(path: String, modName: String): State {
    logger.info { "Load '$path'" }

    return State(
        ELEMENTS.associateWith { loadStorageForType(path, modName, it) },
        path,
        modName
    )
}

fun loadStorageForType(path: String, origin: String, type: String) = when (type) {
    STATISTIC_TYPE -> loadStorage<StatisticId, Statistic>(path, StatisticId(origin, 0))
    STATISTIC_TYPE_TYPE -> loadStorage<StatisticTypeId, StatisticType>(path, StatisticTypeId(origin, 0))
    USER_TYPE -> loadStorage<UserId, User>(path, UserId(origin, 0))
    else -> throw IllegalArgumentException("Unknown type $type")
}

fun State.save() {
    logger.info { "Save to $path" }

    saveStorage(path, getStatisticStorage())
    saveStorage(path, getStatisticTypeStorage())
    saveStorage(path, getUserStorage())
}