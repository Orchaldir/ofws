package at.orchaldir.ofws.network

import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

interface ElementClient<ID : Id, ELEMENT : Element<ID>> {

    suspend fun create(): ID

    suspend fun delete(element: ELEMENT)

    suspend fun delete(id: ID)

    suspend fun getAll(): List<ELEMENT>

    suspend fun update(element: ELEMENT)
}