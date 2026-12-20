package at.orchaldir.ofws.model.utils

import kotlinx.serialization.Serializable

@Serializable
data class LookupEntry<T>(
    val value: T,
    val until: Int,
)

@Serializable
data class Lookup<T>(
    val entries: List<LookupEntry<T>> = emptyList(),
) {
    constructor(value: T) : this(listOf(LookupEntry(value, Int.MAX_VALUE)))

    constructor(current: T, previous: LookupEntry<T>) : this(listOf(previous, LookupEntry(current, Int.MAX_VALUE)))

    fun get(lookupIndex: Int): T {
        return getOrNull(lookupIndex) ?: entries.last().value
    }

    fun getOrNull(lookupIndex: Int): T? {
        entries.forEach { (value, until) ->
            if (lookupIndex <= until) {
                return value
            }
        }

        return null
    }


}
