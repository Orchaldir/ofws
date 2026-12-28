package at.orchaldir.ofws.ui.utils

import androidx.compose.runtime.Composable

@Composable
fun <K : Enum<K>, V> EditMap(
    keys: List<K>,
    map: Map<K, V>,
    minSize: Int,
    onChange: (Map<K, V>) -> Unit,
    editValue: @Composable (V?, (V?) -> Unit) -> Unit,
) {
    val current = map.toMutableMap()
    val canDelete = current.size > minSize
    val update: () -> Unit = {
        onChange(current)
    }

    SpacedColumn {
        keys.forEach { key ->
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