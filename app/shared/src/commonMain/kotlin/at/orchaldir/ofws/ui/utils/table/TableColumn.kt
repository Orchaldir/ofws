package at.orchaldir.ofws.ui.utils.table

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.ui.utils.ShowInt

sealed class TableColumnNew<T> {

    abstract fun name(): String
    abstract fun weight(): Float
    @Composable abstract fun composable(item: T)

}

data class GenericTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val showZero: Boolean = false,
    val content: @Composable (item: T) -> Unit,
) : TableColumnNew<T>() {

    override fun name() = name
    override fun weight() = weight

    @Composable
    override fun composable(item: T) = content(item)
}

data class IntTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val showZero: Boolean = false,
    val content: (item: T) -> Int?,
) : TableColumnNew<T>() {

    override fun name() = name
    override fun weight() = weight

    @Composable
    override fun composable(item: T) {
        val value = content(item)

        if (value != null && (value != 0 || showZero)) {
            ShowInt(value)
        } else {
            Text("")
        }
    }
}

data class StringTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val content: (item: T) -> String,
) : TableColumnNew<T>() {

    override fun name() = name
    override fun weight() = weight

    @Composable
    override fun composable(item: T) {
        Text(content(item))
    }
}