package at.orchaldir.ofws.model

import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId

const val MODEL_VERSION = 1

const val MERGED_DATA_FOLDER = "merged"
const val MODS_FOLDER = "mods"
const val MOD_FILE_NAME = "Mod"
const val LOAD_ORDER_FILE_NAME = "Load Order"
const val JSON_FILE_TYPE = "json"

fun createJsonFileName(name: String) = "$name.$JSON_FILE_TYPE"

const val TEST_ORIGIN = "test"

val CHARACTER_TEMPLATE_ID_0 = CharacterTemplateId(TEST_ORIGIN, 0)
val CHARACTER_TEMPLATE_ID_1 = CharacterTemplateId(TEST_ORIGIN, 1)
val CHARACTER_TEMPLATE_ID_2 = CharacterTemplateId(TEST_ORIGIN, 2)
val CHARACTER_TEMPLATE_ID_UNKNOWN = CharacterTemplateId(TEST_ORIGIN, 99)
val DAMAGE_TYPE_ID_0 = DamageTypeId(TEST_ORIGIN, 0)
val DAMAGE_TYPE_ID_UNKNOWN = DamageTypeId(TEST_ORIGIN, 99)
val STATISTIC_ID_0 = StatisticId(TEST_ORIGIN, 0)
val STATISTIC_ID_1 = StatisticId(TEST_ORIGIN, 1)
val STATISTIC_ID_2 = StatisticId(TEST_ORIGIN, 2)
val STATISTIC_ID_UNKNOWN = StatisticId(TEST_ORIGIN, 99)
val STATISTIC_TYPE_ID_0 = StatisticTypeId(TEST_ORIGIN, 0)
val STATISTIC_TYPE_ID_1 = StatisticTypeId(TEST_ORIGIN, 1)
val STATISTIC_TYPE_ID_2 = StatisticTypeId(TEST_ORIGIN, 2)
val STATISTIC_TYPE_ID_UNKNOWN = StatisticTypeId(TEST_ORIGIN, 99)
val USER_ID_0 = UserId(TEST_ORIGIN, 0)
val USER_ID_UNKNOWN = UserId(TEST_ORIGIN, 99)