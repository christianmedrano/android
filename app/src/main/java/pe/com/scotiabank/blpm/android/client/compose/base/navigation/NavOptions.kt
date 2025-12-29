package pe.com.scotiabank.blpm.android.client.compose.base.navigation

import androidx.navigation3.runtime.NavKey
import kotlin.reflect.KClass

class NavOptions(
    val launchSingleTop: Boolean,
    val clearBackStack: Boolean,
    val popUpToInclusive: Boolean,
    val popUpToRoute: KClass<out NavKey>?,
) {

    class Builder {
        var launchSingleTop: Boolean = true
        var clearBackStack: Boolean = false
        private var popUpToInclusive: Boolean = true
        private var popUpToRoute: KClass<out NavKey>? = null

        fun popUpTo(route: KClass<out NavKey>, inclusive: Boolean = true) {
            popUpToInclusive = inclusive
            popUpToRoute = route
        }

        fun build() = NavOptions(
            launchSingleTop = launchSingleTop,
            clearBackStack = clearBackStack,
            popUpToInclusive = popUpToInclusive,
            popUpToRoute = popUpToRoute,
        )
    }
}