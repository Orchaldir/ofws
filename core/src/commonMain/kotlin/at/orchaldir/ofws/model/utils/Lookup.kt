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
    private val value: T,
    private val entries: List<LookupEntry<T>> = emptyList(),
) {

    constructor(current: T, previous: LookupEntry<T>) : this(current, listOf(previous))

    fun add(newValue: T) = Lookup(newValue, entries + LookupEntry(value, getLastUntil() + 1))

    fun canAdd() = getLastUntil() < Int.MAX_VALUE
    fun canAdd(range: RangeInt) = getSize() < range.max && canAdd()

    fun canInsert(lookupIndex: Int): Boolean {
        var previousUntil = Int.MIN_VALUE

        entries.forEach { (_, until) ->
            if (lookupIndex <= until) {
                return (until - previousUntil) > 1
            }

            previousUntil = until
        }

        return (Int.MAX_VALUE - previousUntil) > 1
    }

    fun canRemove(range: RangeInt): Boolean {
        val size = getSize()

        return size > range.min && size > 1
    }

    fun get(lookupIndex: Int): T {
        entries.forEach { (value, until) ->
            if (lookupIndex <= until) {
                return value
            }
        }

        return value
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

        if (foundEntry) {
            return RangeInt(previousUntil, Int.MAX_VALUE - 1)
        }

        return RangeInt(previousUntil, Int.MAX_VALUE)
    }

    fun getEntries() = entries + LookupEntry(value, Int.MAX_VALUE)

    fun getLastUntil() = entries.lastOrNull()?.until ?: 0

    fun getSize() = entries.size + 1

    fun insert(newUntil: Int, newValue: T): Lookup<T> {
        if (newUntil == Int.MAX_VALUE) {
            return copy(entries = entries + LookupEntry(newValue, getLastUntil() + 1))
        }

        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (value, until) ->
            if (newUntil == until) {
                newEntries.add(LookupEntry(newValue, until - 1))
            } else if (newUntil < until) {
                newEntries.add(LookupEntry(newValue, newUntil))
            }

            newEntries.add(LookupEntry(value, until))
        }

        return copy(entries = newEntries)
    }

    fun remove(until: Int): Lookup<T> {
        if (until == Int.MAX_VALUE) {
            val last = entries.last()
            return Lookup(last.value, entries - last)
        }

        return copy(entries = entries.filter { it.until != until })
    }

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

        return copy(entries = newEntries)
    }

    fun replaceValue(until: Int, newValue: T): Lookup<T> {
        if (until == Int.MAX_VALUE) {
            return copy(value = newValue)
        }

        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (currentValue, currentUntil) ->
            val value = if (currentUntil == until) {
                newValue
            } else {
                currentValue
            }

            newEntries.add(LookupEntry(value, currentUntil))
        }

        return copy(entries = newEntries)
    }


}
