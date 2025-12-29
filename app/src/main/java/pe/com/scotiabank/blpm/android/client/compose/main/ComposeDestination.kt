package pe.com.scotiabank.blpm.android.client.compose.main

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import pe.com.scotiabank.blpm.android.client.compose.installments.InstallmentsRoute

@Serializable
sealed class ComposeDestination : NavKey {

    @Serializable
    object Default : ComposeDestination()

    @Serializable
    class Installments(val route: InstallmentsRoute) : ComposeDestination()
}