package at.orchaldir.ofws.utils.mod

import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray

const val MOD_NAME_0 = "mod0"
const val ELEMENT_NAME_0 = "e_0"
const val ID_0 = "i_0"
const val ID_1 = "i_1"
const val KEY_0 = "a"
const val KEY_1 = "b"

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