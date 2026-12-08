package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementLink(
    elements: List<ELEMENT>,
    id: ID,
) = Text(elements.find { it.id() == id }?.name()?.text ?: "Unknown")
