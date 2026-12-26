package at.orchaldir.ofws.model

import at.orchaldir.ofws.ElementNavRoute
import at.orchaldir.ofws.NavRoute
import at.orchaldir.ofws.utils.Id

data class Navigator(
    private val onUpdate: (NavRoute) -> Unit,
    private val onBack: () -> Unit,
) {
    fun back() = onBack()

    fun <ID : Id> editElement(id: ID) = onUpdate(ElementNavRoute.Edit(id))

    fun <ID : Id> showElementDetails(id: ID) = onUpdate(ElementNavRoute.Details(id))

}
