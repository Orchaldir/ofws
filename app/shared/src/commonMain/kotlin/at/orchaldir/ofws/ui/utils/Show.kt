package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

@Composable
fun ShowInt(value: Int) = Text(value.toString())

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ShowName(element: ELEMENT) =
    ShowName(element.name())

@Composable
fun ShowName(name: Name) = Text(name.text)