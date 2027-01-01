package at.orchaldir.ofws

import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith


inline fun <reified T : Throwable> assertFailMessage(message: String, block: () -> Unit) {
    val exception = assertFailsWith<T> { block() }
    assertEquals(message, exception.message)
}

inline fun <reified T : Throwable> assertFailMessageRegex(messageRegex: String, block: () -> Unit) {
    val exception = assertFailsWith<T> { block() }
    val regex = messageRegex.toRegex()
    assertTrue(regex.matches(exception.message ?: ""))
}

fun assertIllegalArgument(message: String, block: () -> Unit) =
    assertFailMessage<IllegalArgumentException>(message, block)

fun assertIllegalState(message: String, block: () -> Unit) =
    assertFailMessage<IllegalStateException>(message, block)

fun assertIllegalStateRegex(messageRegex: String, block: () -> Unit) =
    assertFailMessageRegex<IllegalStateException>(messageRegex, block)
