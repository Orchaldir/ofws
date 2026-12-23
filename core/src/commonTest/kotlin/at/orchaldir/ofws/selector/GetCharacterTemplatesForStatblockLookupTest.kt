package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_0
import at.orchaldir.ofws.model.character.CharacterTemplate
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

}