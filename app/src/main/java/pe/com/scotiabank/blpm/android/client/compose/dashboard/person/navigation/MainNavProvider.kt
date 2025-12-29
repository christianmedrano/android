package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation

import androidx.fragment.compose.AndroidFragment
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.Navigator
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.HomeScreen
import pe.com.scotiabank.blpm.android.client.compose.dashboard.shared.Route
import pe.com.scotiabank.blpm.android.client.foryou.marketplace.ForYouFragment
import pe.com.scotiabank.blpm.android.client.newdashboard.mylist.Intention
import pe.com.scotiabank.blpm.android.client.newdashboard.mylist.NewMyListFragment
import pe.com.scotiabank.blpm.android.client.newdashboard.plin.IntentionPlin
import pe.com.scotiabank.blpm.android.client.newdashboard.plin.navhost.NavHostPlinFragment
import pe.com.scotiabank.blpm.android.client.profilesettings.myaccount.IntentionAccount
import pe.com.scotiabank.blpm.android.client.profilesettings.myaccount.MyAccountFragment

fun mainNavProvider(navigator: Navigator): (NavKey) -> NavEntry<NavKey> = entryProvider {

    entry<Route.Home> {
        HomeScreen()
    }

    entry<Route.MyList> {
        AndroidFragment(
            clazz = NewMyListFragment::class.java,
        ) { fragment ->
            fragment.viewModel.receiveEvent(event = Intention.NOTIFY_CLICK_ON_MY_LIST_TAB)
        }
    }

    entry<Route.Plin> {
        AndroidFragment(
            clazz = NavHostPlinFragment::class.java,
        ) { fragment ->
            fragment.viewModel.receiveEvent(event = IntentionPlin.NOTIFY_CLICK_ON_PLIN_TAB)
        }
    }

    entry<Route.ForYou> {
        AndroidFragment(
            clazz = ForYouFragment::class.java,
        ) { fragment ->
            fragment.viewModel.receiveEvent(event = IntentionAccount.NOTIFY_CLICK_ON_FOR_YOU_TAB)
        }
    }

    entry<Route.MyAccount> {
        AndroidFragment(
            clazz = MyAccountFragment::class.java,
        ) { fragment ->
            fragment.viewModel.receiveEvent(event = IntentionAccount.NOTIFY_CLICK_ON_MY_ACCOUNT_TAB)
        }
    }
}