package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_1
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_2
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class GetCharacterTemplatesForStatblockLookupTest {

    @Test
    fun `Cannot lookup statblock from itself`() {
        val template = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)
        val state = ElementState(Storage(template))

        assertEquals(emptyList(), state.getCharacterTemplatesForStatblockLookup(CHARACTER_TEMPLATE_ID_0))
    }

    @Test
    fun `Can lookup another template`() {
        val template0 = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)
        val template1 = CharacterTemplate(CHARACTER_TEMPLATE_ID_1)
        val template2 = CharacterTemplate(CHARACTER_TEMPLATE_ID_2)
        val state = ElementState(Storage(listOf(template0, template1, template2)))

        assertEquals(
            listOf(template1, template2),
            state.getCharacterTemplatesForStatblockLookup(CHARACTER_TEMPLATE_ID_0),
        )
    }

    @Test
    fun `Cannot lookup each other`() {
        val template0 = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)
        val template1 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_1, statblock = UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0))
        val state = ElementState(Storage(listOf(template0, template1)))

        assertEquals(
            emptyList(),
            state.getCharacterTemplatesForStatblockLookup(CHARACTER_TEMPLATE_ID_0),
        )
    }

    @Test
    fun `Cannot form a circle`() {
        val template0 = CharacterTemplate(CHARACTER_TEMPLATE_ID_0)
        val template1 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_1, statblock = ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_2))
        val template2 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_2, statblock = UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0))
        val state = ElementState(Storage(listOf(template0, template1, template2)))

        assertEquals(
            emptyList(),
            state.getCharacterTemplatesForStatblockLookup(CHARACTER_TEMPLATE_ID_0),
        )
    }

    @Test
    fun `Handle a circle`() {
        val template0 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_0, statblock = ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_1))
        val template1 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_1, statblock = ModifyStatblockOfTemplate(CHARACTER_TEMPLATE_ID_2))
        val template2 =
            CharacterTemplate(CHARACTER_TEMPLATE_ID_2, statblock = UseStatblockOfTemplate(CHARACTER_TEMPLATE_ID_0))
        val state = ElementState(Storage(listOf(template0, template1, template2)))

        assertEquals(
            emptyList(),
            state.getCharacterTemplatesForStatblockLookup(CHARACTER_TEMPLATE_ID_0),
        )
    }

}