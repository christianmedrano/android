package pe.com.scotiabank.blpm.android.client.compose.dashboard.person

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.BaseNavDisplay
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.Navigator
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.component.NavigationBar
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation.NavigationItem
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation.mainNavProvider

@Composable
fun PersonDashboardScreen(
    restartInactivityTimer: () -> Unit,
    startNavigation: NavigationItem = NavigationItem.HOME,
    viewModel: PersonDashboardViewModel = hiltViewModel<PersonDashboardViewModel>(),
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val activity: Activity? = LocalActivity.current
    val navBackStack: NavBackStack<NavKey> = rememberNavBackStack(startNavigation.route)
    val navigator = Navigator(
        navBackStack = navBackStack,
        closeActivity = { activity?.finish() },
        restartInactivityTimer = restartInactivityTimer,
    )

    LaunchedEffect(Unit) {
        viewModel.getNavigationItems()
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(CanvasTheme.colorSemantic.backgroundDefault),
        bottomBar = {
            NavigationBar(
                navBackStack = navBackStack,
                startDestination = startNavigation,
                navigationItems = state.navigationItems,
            )
        }
    ) { paddingValues ->
        BaseNavDisplay(
            navBackStack = navBackStack,
            entryProvider = mainNavProvider(navigator),
            goBack = navigator::goBack,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = CanvasTheme.shapeSemantic.space200),
        )
    }
}