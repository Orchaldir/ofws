package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.utils.math.RangeInt

@Composable
fun <T> EditList(
    values: List<T>,
    range: RangeInt,
    onChange: (List<T>) -> Unit,
    addValue: (Int) -> T,
    editValue: @Composable (Int, T, (T) -> Unit) -> Unit,
) = EditList(
    values,
    range.min,
    range.max,
    onChange,
    addValue,
    editValue,
)

@Composable
fun <T> EditList(
    values: List<T>,
    minSize: Int,
    maxSize: Int,
    onChange: (List<T>) -> Unit,
    addValue: (Int) -> T,
    editValue: @Composable (Int, T, (T) -> Unit) -> Unit,
) {
    val current = remember { values.withIndex().toList().toMutableStateList() }
    var next by remember { mutableStateOf(values.size) }
    val canDelete = current.size > minSize
    val update: () -> Unit = {
        onChange(current.map { it.value })
    }

    SpacedLazyColumn {
        itemsIndexed(
            current,
            { _, entry -> entry.index },
        ) { index, entry ->
            SpacedRow {
                DeleteIconButton(canDelete) {
                    current.removeAt(index)

                    update()
                }

                editValue(index, entry.value) {
                    current[index] = IndexedValue(entry.index, it)

                    update()
                }
            }
        }
    }

    if (current.size < maxSize) {
        AddButton {
            val newValue = addValue(current.size)
            current += IndexedValue(next++, newValue)

            update()
        }
    }
}