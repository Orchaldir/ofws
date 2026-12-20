package at.orchaldir.ofws.model.utils.math

import at.orchaldir.ofws.assertIllegalArgument
import kotlin.test.Test

class RangeIntTest {

    @Test
    fun `Max is smaller than Min`() {
        assertIllegalArgument("Test's max must be greater or equal than its min!") {
            RangeInt(10, 5).validate("Test")
        }
    }

    @Test
    fun `Max is equal to Min`() {
        RangeInt(10, 10).validate("Test")
    }

    @Test
    fun `Max is greater than Min`() {
        RangeInt(10, 20).validate("Test")
    }
}