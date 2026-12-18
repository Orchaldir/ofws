package at.orchaldir.ofws.routes

import at.orchaldir.ofws.model.character.CHARACTER_TEMPLATE
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.user.UserId
import io.ktor.resources.*

@Resource("/$CHARACTER_TEMPLATE")
class CharacterTemplateRoutes {

    @Resource("create")
    class Create(val parent: CharacterTemplateRoutes = CharacterTemplateRoutes())

    @Resource("delete")
    class Delete(val id: CharacterTemplateId, val parent: CharacterTemplateRoutes = CharacterTemplateRoutes())

    @Resource("all")
    class GetAll(val parent: CharacterTemplateRoutes = CharacterTemplateRoutes())

    @Resource("get")
    class Get(val id: CharacterTemplateId, val parent: CharacterTemplateRoutes = CharacterTemplateRoutes())

}
