package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.character.CHARACTER_TEMPLATE
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DAMAGE_TYPE
import at.orchaldir.ofws.model.rpg.combat.DamageType
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.user.USER
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.*

fun loadState(path: String, modName: String): ServerState {
    logger.info { "Load '$path'" }

    val elements = ElementState(
        ELEMENTS.associateWith { loadStorageForType(path, modName, it) }
    )

    return ServerState(elements, path, modName)
}

fun loadStorageForType(path: String, origin: String, type: String) = when (type) {
    CHARACTER_TEMPLATE -> loadStorage<CharacterTemplateId, CharacterTemplate>(path, CharacterTemplateId(origin, 0))
    DAMAGE_TYPE -> loadStorage<DamageTypeId, DamageType>(path, DamageTypeId(origin, 0))
    STATISTIC -> loadStorage<StatisticId, Statistic>(path, StatisticId(origin, 0))
    STATISTIC_TYPE -> loadStorage<StatisticTypeId, StatisticType>(path, StatisticTypeId(origin, 0))
    USER -> loadStorage<UserId, User>(path, UserId(origin, 0))
    else -> throw IllegalArgumentException("Unknown type $type")
}

fun ServerState.save() {
    logger.info { "Save to $path" }

    saveStorage(path, elements.getCharacterTemplateStorage())
    saveStorage(path, elements.getDamageTypeStorage())
    saveStorage(path, elements.getStatisticStorage())
    saveStorage(path, elements.getStatisticTypeStorage())
    saveStorage(path, elements.getUserStorage())
}