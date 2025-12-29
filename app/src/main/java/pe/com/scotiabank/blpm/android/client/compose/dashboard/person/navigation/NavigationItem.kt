package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.compose.dashboard.shared.Route
import pe.com.scotiabank.blpm.android.client.util.TemplatesUtil

enum class NavigationItem(
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
    val route: Route,
    val key: String,
) {

    HOME(
        label = R.string.tab_home,
        icon = com.scotiabank.icons.functional.R.drawable.ic_home_dark_blue_24,
        route = Route.Home,
        key = TemplatesUtil.HOME_KEY,
    ),

    MY_LIST(
        label = R.string.tab_my_list,
        icon = com.scotiabank.icons.functional.R.drawable.ic_list_dark_blue_24,
        route = Route.MyList,
        key = TemplatesUtil.MY_LIST_KEY,
    ),

    PLIN(
        label = R.string.tab_plin,
        icon = com.scotiabank.icons.functional.R.drawable.ic_coin_dark_blue_24,
        route = Route.Plin,
        key = TemplatesUtil.CONTACTS_KEY,
    ),

    FOR_YOU(
        label = R.string.tab_notices,
        icon = com.scotiabank.icons.functional.R.drawable.ic_cart_dark_blue_24,
        route = Route.ForYou,
        key = TemplatesUtil.NOTIFICATIONS_KEY,
    ),

    MY_ACCOUNT(
        label = R.string.tab_my_account,
        icon = com.scotiabank.icons.functional.R.drawable.ic_username_dark_blue_24,
        route = Route.MyAccount,
        key = TemplatesUtil.MORE_KEY,
    )
}