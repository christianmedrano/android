package pe.com.scotiabank.blpm.android.client.compose.dashboard.shared

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Route() : NavKey {

    @Serializable
    object Home: Route()

    @Serializable
    object MyList: Route()

    @Serializable
    object Plin: Route()

    @Serializable
    object ForYou: Route()

    @Serializable
    object MyAccount: Route()

    @Serializable
    object ScotiaPay: Route()
}