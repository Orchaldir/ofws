package at.orchaldir.ofws.model.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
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

    fun add(value: T) = Lookup(entries + LookupEntry(value, getLastUntil() + 1))

    fun canAdd() = getLastUntil() < Int.MAX_VALUE
    fun canAdd(range: RangeInt) = entries.size < range.max && canAdd()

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

    fun getEditRange(until: Int): RangeInt {
        var previousUntil = Int.MIN_VALUE
        var foundEntry = false

        entries.forEach { (_, currentUntil) ->
            if (foundEntry) {
                return RangeInt(previousUntil, currentUntil - 1)
            }
            else if (until <= currentUntil) {
                foundEntry = true
            } else {
                previousUntil = currentUntil + 1
            }
        }

        return RangeInt(previousUntil, Int.MAX_VALUE)
    }

    fun getLastUntil() = entries.lastOrNull()?.until ?: 0

    fun replaceUntil(old: Int, new: Int): Lookup<T> {
        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (value, until) ->
            val u = if (old == until) {
                new
            } else {
                until
            }

            newEntries.add(LookupEntry(value, u))
        }

        return Lookup(newEntries)
    }

    fun replaceValue(until: Int, newValue: T): Lookup<T> {
        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (currentValue, currentUntil) ->
            val value = if (currentUntil == until) {
                newValue
            } else {
                currentValue
            }

            newEntries.add(LookupEntry(value, currentUntil))
        }

        return Lookup(newEntries)
    }


}
