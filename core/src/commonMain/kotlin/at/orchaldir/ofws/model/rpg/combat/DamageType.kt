package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.selector.getCharacterTemplatesUsing
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.utils.*
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

const val DAMAGE_TYPE = "Damage Type"

@JvmInline
@Serializable
value class DamageTypeId(val identifier: String) : Id {

    constructor(origin: String, index: Int) : this(createIdentifier(origin, index))

    override fun type() = DAMAGE_TYPE
    override fun identifier() = identifier
}

@Serializable
data class DamageType(
    val id: DamageTypeId,
    val name: Name = Name.init(id),
    //val short: NotEmptyString? = null,
) : Element<DamageTypeId> {

    override fun id() = id
    override fun name() = name

    override fun getUsage(state: ElementState) = ElementUsage(id)
        .addElements(state.getCharacterTemplatesUsing(id))

    override fun validate(state: ServerState) = doNothing()

}