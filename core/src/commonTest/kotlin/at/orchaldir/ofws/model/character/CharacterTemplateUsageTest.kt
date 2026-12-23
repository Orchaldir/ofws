package at.orchaldir.ofws.model.character

import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_1
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.utils.*
import kotlin.test.Test
import kotlin.test.assertEquals

class CharacterTemplateUsageTest {
    private val template0 = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)

    @Test
    fun `A character template used by another`() {
        val lookup = UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0)
        val template1 = CharacterTemplate(CHARACTER_TEMPLATE_ID_1, statblock = lookup)
        val state = ElementState(Storage(listOf(template0, template1)))

        assertUsage(state, template0, template1)
    }

    @Test
    fun `A character template modified by another`() {
        val lookup = ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0)
        val template1 = CharacterTemplate(CHARACTER_TEMPLATE_ID_1, statblock = lookup)
        val state = ElementState(Storage(listOf(template0, template1)))

        assertUsage(state, template0, template1)
    }

    private fun <ID : Id, ELEMENT : Element<ID>> assertUsage(
        state: ElementState,
        template: CharacterTemplate,
        blockingElement: ELEMENT? = null,
    ) {
        assertEquals(
            ElementUsage(CHARACTER_TEMPLATE_ID_0).addElement(blockingElement),
            template.getUsage(state),
        )
    }
}