package at.orchaldir.ofws.ui.utils.table

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.ShowEnum
import at.orchaldir.ofws.ui.utils.ShowInt
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

sealed class TableColumn<T> {

    abstract fun name(): String
    abstract fun weight(): Float
    open fun isSortable(): Boolean = false

    @Composable
    abstract fun composable(item: T)
    open fun sort(items: List<T>): List<T> = items

}

data class ElementNameTableColumn<ID : Id, ELEMENT : Element<ID>>(
    val state: GuiState,
    val name: String = "Name",
    val weight: Float = 1f,
) : TableColumn<ELEMENT>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: ELEMENT) = ElementLink(item, state.navigator::showElementDetails)

    override fun sort(items: List<ELEMENT>): List<ELEMENT> = items
        .sortedBy { it.name().text }
}

data class EnumTableColumn<T, E : Enum<E>>(
    val name: String,
    val weight: Float = 1f,
    val content: (item: T) -> E,
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) = ShowEnum(content(item))

    override fun sort(items: List<T>): List<T> = items
        .sortedBy { content(it) }
}

data class GenericTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val showZero: Boolean = false,
    val content: @Composable (item: T) -> Unit,
) : TableColumn<T>() {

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
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) {
        val value = content(item)

        if (value != null && (value != 0 || showZero)) {
            if (value == Int.MAX_VALUE) {
                Text("Max")
            } else {
                ShowInt(value)
            }
        } else {
            Text("")
        }
    }

    override fun sort(items: List<T>): List<T> = items
        .sortedBy { content(it) }
}

data class LinkTableColumn<ID : Id, T>(
    val name: String,
    val state: GuiState,
    val weight: Float = 1f,
    val getId: (item: T) -> ID,
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) =
        ElementLink(state, getId(item), state.navigator::showElementDetails)

    override fun sort(items: List<T>): List<T> = items
        .sortedBy {
            val id = getId(it)

            state.elements().getStorage(id).get(id)?.name()?.text
        }
}

data class NameTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val content: (item: T) -> Name,
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) = Text(content(item).text)

    override fun sort(items: List<T>): List<T> = items
        .sortedBy { content(it).text }
}

data class NotEmptyStringTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val content: (item: T) -> NotEmptyString,
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) = Text(content(item).text)

    override fun sort(items: List<T>): List<T> = items
        .sortedBy { content(it).text }
}

data class StringTableColumn<T>(
    val name: String,
    val weight: Float = 1f,
    val content: (item: T) -> String,
) : TableColumn<T>() {

    override fun name() = name
    override fun weight() = weight
    override fun isSortable() = true

    @Composable
    override fun composable(item: T) = Text(content(item))

    override fun sort(items: List<T>): List<T> = items
        .sortedBy { content(it) }
}