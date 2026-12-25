package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject

const val MOD_NAME_0 = "mod0"
const val ELEMENT_NAME_0 = "e_0"
const val ID_0 = "i_0"
const val ID_1 = "i_1"
const val KEY_0 = "a"
const val KEY_1 = "b"
const val TEST_VERSION = 1

// diff

val added0 = buildJsonObject {
    put(KEY_0, 42)
}
val added1 = buildJsonObject {
    put(KEY_1, 100)
}
val changed0 = buildJsonObject {
    put(KEY_0, 200)
}
val changedList = buildJsonObject {
    putJsonArray(KEY_0) {
        add("x")
        add("y")
        add("z")
    }
}
val removed0 = buildJsonObject {
    putJsonArray(FIELDS_REMOVED_KEY) {
        add(KEY_0)
    }
}
val removed1 = buildJsonObject {
    putJsonArray(FIELDS_REMOVED_KEY) {
        add(KEY_1)
    }
}
val recursiveAdded0 = buildJsonObject {
    put(KEY_0, added0)
}
val recursiveAdded1 = buildJsonObject {
    put(KEY_0, added1)
}
val recursiveRemoved0 = buildJsonObject {
    put(KEY_0, removed0)
}
val recursiveRemoved1 = buildJsonObject {
    put(KEY_0, removed1)
}

// elements

val emptyElement = buildJsonObject {
    put(ID_KEY, ID_0)
}
val element0 = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 42)
}
val element1 = buildJsonObject {
    put(ID_KEY, ID_1)
    put(KEY_1, 100)
}
val elementWithOtherKey = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_1, 100)
}
val elementWithOtherValue = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 200)
}
val elementWithBothKeys = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 42)
    put(KEY_1, 100)
}
val recursive = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, element0)
}
val recursiveOtherKey = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, elementWithOtherKey)
}
val recursiveBothKeys = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, elementWithBothKeys)
}
val elementWithList0 = buildJsonObject {
    put(ID_KEY, ID_0)
    putJsonArray(KEY_0) {
        add("a")
        add("b")
        add("c")
    }
}
val elementWithList1 = buildJsonObject {
    put(ID_KEY, ID_0)
    putJsonArray(KEY_0) {
        add("x")
        add("y")
        add("z")
    }
}

// mods

val emptyMod = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
}
val noElementsMod = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonObject(ELEMENTS_KEY) {
    }
}
val modWith0 = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonObject(ELEMENTS_KEY) {
        put(ID_0, element0)
    }
}
val modWithAlternate0 = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonObject(ELEMENTS_KEY) {
        put(ID_0, elementWithOtherValue)
    }
}
val modWith1 = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonObject(ELEMENTS_KEY) {
        put(ID_1, element1)
    }
}
val modWith01 = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonObject(ELEMENTS_KEY) {
        put(ID_0, element0)
        put(ID_1, element1)
    }
}
val modRemoving0 = buildJsonObject {
    put(VERSION_KEY, TEST_VERSION)
    putJsonArray(ELEMENTS_REMOVED_KEY) {
        add(ID_0)
    }
}