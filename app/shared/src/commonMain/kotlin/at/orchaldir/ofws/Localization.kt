package at.orchaldir.ofws

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.user.UserRole
import com.hyperether.resources.pluralStringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.role_admin
import ofws.app.shared.generated.resources.role_player

@Composable
fun UserRole.localize(quantity: Int = 1): String {
    val key = when (this) {
        UserRole.Admin -> Res.plurals.role_admin
        UserRole.Player -> Res.plurals.role_player
    }


    return pluralStringResource(key, quantity)
}