package at.orchaldir.ofws.action

import at.orchaldir.ofws.action.data.LOAD_DATA
import at.orchaldir.ofws.action.element.reduceCreateElement
import at.orchaldir.ofws.action.element.reduceDeleteElement
import at.orchaldir.ofws.action.element.reduceUpdateElement
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.utils.redux.Reducer

val REDUCER: Reducer<Action, ServerState> = { state, action ->
    when (action) {
        // data
        is LoadDataAction -> LOAD_DATA(state, action)
        // elements
        is CreateAction<*> -> reduceCreateElement(state, action.id)
        is DeleteAction<*> -> reduceDeleteElement(state, action.id)
        is UpdateAction<*, *> -> reduceUpdateElement(state, action.element)
    }
}
