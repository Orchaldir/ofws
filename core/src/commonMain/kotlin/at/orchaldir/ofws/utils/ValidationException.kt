package at.orchaldir.ofws.utils

class ElementValidationException(
    val id: Id,
    inner: Exception,
) : Exception("${id.print()} is invalid: ${inner.message}", inner)