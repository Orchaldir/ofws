package at.orchaldir.ofws.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
inline fun <reified K : Enum<K>, V> EditMap(
    map: Map<K, V>,
    minSize: Int,
    crossinline onChange: (Map<K, V>) -> Unit,
    crossinline editValue: @Composable (V?, (V?) -> Unit) -> Unit,
) {
    val current = remember { map.toMutableMap() }
    val canDelete = current.size > minSize
    val update: () -> Unit = {
        onChange(current)
    }

    SpacedColumn {
        enumValues<K>().forEach { key ->
            SpacedRow {
                DeleteIconButton(canDelete) {
                    current.remove(key)

                    update()
                }

                Field(key.toString()) {
                    editValue(current[key]) {
                        if (it != null) {
                            current[key] = it
                        } else {
                            current.remove(key)
                        }

                        update()
                    }
                }
            }
        }
    }
}