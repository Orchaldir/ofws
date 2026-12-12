package at.orchaldir.ofws.action.data

import at.orchaldir.ofws.action.LoadDataAction
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.loadState
import at.orchaldir.ofws.utils.redux.Reducer
import at.orchaldir.ofws.utils.redux.noFollowUps

val LOAD_DATA: Reducer<LoadDataAction, ServerState> = { _, action ->
    val newState = loadState(action.path, "app")

    newState.validate()

    noFollowUps(newState)
}