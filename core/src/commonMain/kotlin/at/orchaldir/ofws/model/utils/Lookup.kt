package at.orchaldir.ofws.model.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlinx.serialization.Serializable

@Serializable
data class LookupEntry<T>(
    val until: Int,
    val value: T,
)

@ConsistentCopyVisibility
@Serializable
data class Lookup<T> private constructor(
    private val value: T,
    private val entries: List<LookupEntry<T>> = emptyList(),
) {

    constructor(current: T, previous: LookupEntry<T>) : this(current, listOf(previous))

    companion object {
        fun <T> create(value: T, entries: List<LookupEntry<T>> = emptyList()) = Lookup<T>(
            value,
            entries.sortedBy { it.until },
        )
    }

    fun add(newValue: T) = Lookup(newValue, entries + LookupEntry(getLastUntil() + 1, value))

    fun canAdd() = getLastUntil() < Int.MAX_VALUE
    fun canAdd(range: RangeInt) = getSize() < range.max && canAdd()

    fun canInsert(lookupIndex: Int): Boolean {
        var previousUntil = Int.MIN_VALUE

        entries.forEach { (until, _) ->
            if (lookupIndex <= until) {
                return (until.toLong() - previousUntil.toLong()) > 1
            }

            previousUntil = until
        }

        return (Int.MAX_VALUE.toLong() - previousUntil.toLong()) > 1
    }

    fun canRemove(range: RangeInt): Boolean {
        val size = getSize()

        return size > range.min && size > 1
    }

    fun get(lookupIndex: Int): T {
        entries.forEach { (until, value) ->
            if (lookupIndex <= until) {
                return value
            }
        }

        return value
    }

    fun getEditRange(until: Int): RangeInt {
        var previousUntil = Int.MIN_VALUE
        var foundEntry = false

        entries.forEach { (currentUntil, _) ->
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

    fun getEntries() = entries + LookupEntry(Int.MAX_VALUE, value)

    fun getLastUntil() = entries.lastOrNull()?.until ?: 0

    fun getSize() = entries.size + 1

    fun insert(newUntil: Int, newValue: T): Lookup<T> {
        if (newUntil == Int.MAX_VALUE) {
            return Lookup(value, entries + LookupEntry(getLastUntil() + 1, newValue))
        }

        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()
        var hasInserted = false

        entries.forEach { (until, value) ->
            if (!hasInserted && newUntil == until) {
                newEntries.add(LookupEntry(until - 1, newValue))
                hasInserted = true
            } else if (!hasInserted && newUntil < until) {
                newEntries.add(LookupEntry(newUntil, newValue))
                hasInserted = true
            }

            newEntries.add(LookupEntry(until, value))
        }

        if (!hasInserted) {
            newEntries.add(LookupEntry(newUntil, newValue))
        }

        return Lookup(value, newEntries)
    }

    fun remove(until: Int): Lookup<T> {
        if (until == Int.MAX_VALUE) {
            val last = entries.last()
            return Lookup(last.value, entries - last)
        }

        return Lookup(value, entries.filter { it.until != until })
    }

    fun updateUntil(old: Int, new: Int): Lookup<T> {
        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (until, value) ->
            val u = if (old == until) {
                new
            } else {
                until
            }

            newEntries.add(LookupEntry(u, value))
        }

        return create(value, newEntries)
    }

    fun updateValue(until: Int, newValue: T): Lookup<T> {
        if (until == Int.MAX_VALUE) {
            return Lookup(newValue, entries)
        }

        val newEntries: MutableList<LookupEntry<T>> = mutableListOf()

        entries.forEach { (currentUntil, currentValue) ->
            val value = if (currentUntil == until) {
                newValue
            } else {
                currentValue
            }

            newEntries.add(LookupEntry(currentUntil, value))
        }

        return Lookup(value, newEntries)
    }


}
