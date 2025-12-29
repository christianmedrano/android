package pe.com.scotiabank.blpm.android.client.compose.base.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import pe.com.scotiabank.blpm.android.domain.util.Constant
import kotlin.reflect.KClass

class Navigator(
    private val navBackStack: NavBackStack<NavKey>,
    private val closeActivity: () -> Unit,
    private val restartInactivityTimer: () -> Unit,
) {

    fun goBack() {
        restartInactivityTimer()
        if (navBackStack.size > SIZE_ONE) navBackStack.removeLastOrNull() else closeActivity()
    }

    fun navigate(route: NavKey, navOptionsBuilder: NavOptions.Builder.() -> Unit = {}) {
        val navOptions: NavOptions = NavOptions.Builder().apply(navOptionsBuilder).build()
        navigate(route = route, navOptions = navOptions)
    }

    private fun navigate(route: NavKey, navOptions: NavOptions) {
        handleNavOptions(navOptions)

        val canNavigate: Boolean = checkCanNavigate(route, navOptions.launchSingleTop)
        if (canNavigate) {
            navBackStack.add(route)
            restartInactivityTimer()
        }
    }

    private fun handleNavOptions(navOptions: NavOptions) {
        if (navOptions.clearBackStack) {
            navBackStack.clear()
            return
        }
        if (navOptions.popUpToRoute != null) {
            popUpTo(route = navOptions.popUpToRoute, inclusive = navOptions.popUpToInclusive)
        }
    }

    private fun popUpTo(route: KClass<out NavKey>, inclusive: Boolean = true) {
        var index: Int = navBackStack.indexOfLast { navKey -> navKey::class == route }
        if (Constant.INVALID_INDEX == index) return

        if (!inclusive) index++

        while (navBackStack.lastIndex >= index) {
            navBackStack.removeLastOrNull()
        }
    }

    private fun checkCanNavigate(route: NavKey, launchSingleTop: Boolean): Boolean {
        if (!launchSingleTop) return true
        val lastRoute: NavKey = navBackStack.lastOrNull() ?: return true
        return route::class.java != lastRoute::class.java
    }

    companion object {
        private const val SIZE_ONE = 1
    }
}