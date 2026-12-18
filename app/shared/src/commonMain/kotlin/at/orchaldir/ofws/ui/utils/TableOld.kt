package at.orchaldir.ofws.ui.utils

import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import com.mamon.tablekmp.model.TableColumn

fun <ID : Id, ELEMENT : Element<ID>> nameColumn() = TableColumn<ELEMENT>("Name") { ShowName(it) }

fun <ID : Id, ELEMENT : Element<ID>> skipZeroColumn(
    name: String,
    getValue: (ELEMENT) -> Int?,
) =
    TableColumn<ELEMENT>(name) { SkipZero(getValue(it)) }