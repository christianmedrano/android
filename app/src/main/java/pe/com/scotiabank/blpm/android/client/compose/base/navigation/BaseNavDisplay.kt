package pe.com.scotiabank.blpm.android.client.compose.base.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay

private const val ANIM_DURATION = 300

@Composable
fun BaseNavDisplay(
    navBackStack: NavBackStack<NavKey>,
    entryProvider: (NavKey) -> NavEntry<NavKey>,
    goBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NavDisplay(
        backStack = navBackStack,
        modifier = modifier,
        onBack = goBack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider,
        transitionSpec = { enterTransition() },
        popTransitionSpec = { exitTransition() },
        predictivePopTransitionSpec = { exitTransition() }
    )
}

private fun enterTransition(): ContentTransform = slideInHorizontally(
    initialOffsetX = { it },
    animationSpec = tween(ANIM_DURATION)
) togetherWith slideOutHorizontally(
    targetOffsetX = { -it },
    animationSpec = tween(ANIM_DURATION)
)

private fun exitTransition(): ContentTransform = slideInHorizontally(
    initialOffsetX = { -it },
    animationSpec = tween(ANIM_DURATION)
) togetherWith slideOutHorizontally(
    targetOffsetX = { it },
    animationSpec = tween(ANIM_DURATION)
)