package pe.com.scotiabank.blpm.android.client.compose.main

import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.Navigator
import pe.com.scotiabank.blpm.android.client.compose.installments.installmentsNavProvider

fun mainNavProvider(navigator: Navigator): (NavKey) -> NavEntry<NavKey> = entryProvider {

    entry<ComposeDestination.Default> {
        DefaultScreen(goBack = navigator::goBack)
    }

    installmentsNavProvider(navigator)
}