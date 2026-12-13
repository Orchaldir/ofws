package at.orchaldir.ofws.action.element

import at.orchaldir.ofws.action.CreateAction
import at.orchaldir.ofws.action.REDUCER
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.USER_ID_0
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class CreateTest {

    @Test
    fun `Create an element with the correct id`() {
        val state = REDUCER.invoke(ServerState(), CreateAction(USER_ID_0)).first
        val actual = state.elements.getUserStorage()

        assertEquals(Storage(User(USER_ID_0)), actual)
    }

}