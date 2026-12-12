package at.orchaldir.ofws.model.user

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val USER_TYPE = "User"

@JvmInline
@Serializable
value class UserId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = USER_TYPE
    override fun identifier() = identifier
}

@Serializable
data class User(
    val id: UserId,
    val name: Name = Name.init(id),
    val role: UserRole = UserRole.Player,
) : Element<UserId> {

    override fun id() = id
    override fun name() = name

    override fun canDelete(state: ElementState) = DeleteResult(id)

    override fun validate(state: ServerState) = doNothing()

}