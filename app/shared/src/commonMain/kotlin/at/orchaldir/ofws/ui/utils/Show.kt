package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.nameWithSpaces

@Composable
fun <T : Enum<T>> ShowEnum(value: T) = Text(value.nameWithSpaces())

@Composable
fun ShowInt(value: Int) = Text(value.toString())

@Composable
fun SkipZero(value: Int?) {
    if (value != null && value != 0) {
        ShowInt(value)
    } else {
        Text("")
    }
}

@Composable
fun ShowName(element: Element<*>) =
    ShowName(element.name())

@Composable
fun ShowName(name: Name) = Text(name.text)