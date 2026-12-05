package at.orchaldir.ofws.model.user

import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.createIdentifier
import at.orchaldir.ofws.utils.doNothing
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val USER_TYPE = "User"

@JvmInline
@Serializable
value class UserId(val identifier: String) : Id {

    constructor(origin: String, index: Int): this(createIdentifier(origin, index))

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

    override fun canDelete(state: State) = DeleteResult(id)

    override fun validate(state: State) = doNothing()

}