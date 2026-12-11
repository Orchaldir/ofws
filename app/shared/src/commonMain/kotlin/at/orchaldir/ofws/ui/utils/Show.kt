package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.utils.name.Name

@Composable
fun ShowInt(value: Int) = Text(value.toString())

@Composable
fun ShowName(name: Name) = Text(name.text)