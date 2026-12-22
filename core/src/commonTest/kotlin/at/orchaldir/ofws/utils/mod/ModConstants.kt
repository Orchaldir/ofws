package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray

const val MOD_NAME_0 = "mod0"
const val ELEMENT_NAME_0 = "e_0"
const val ID_0 = "i_0"
const val KEY_0 = "a"
const val KEY_1 = "b"

val emptyElement = buildJsonObject {
    put(ID_KEY, ID_0)
}
val element = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 42)
}
val otherKey = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_1, 100)
}
val otherValue = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 200)
}
val bothKeys = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, 42)
    put(KEY_1, 100)
}
val recursive = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, element)
}
val recursiveOtherKey = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, otherKey)
}
val recursiveBothKeys = buildJsonObject {
    put(ID_KEY, ID_0)
    put(KEY_0, bothKeys)
}
val list0 = buildJsonObject {
    put(ID_KEY, ID_0)
    putJsonArray(KEY_0) {
        add("a")
        add("b")
        add("c")
    }
}
val list1 = buildJsonObject {
    put(ID_KEY, ID_0)
    putJsonArray(KEY_0) {
        add("x")
        add("y")
        add("z")
    }
}