package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.component

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import pe.com.scotiabank.blpm.android.client.compose.component.text.Body2
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation.NavigationItem

@Composable
fun NavigationBar(
    navBackStack: NavBackStack<NavKey>,
    startDestination: NavigationItem,
    navigationItems: List<NavigationItem>,
) {

    NavigationBar(
        containerColor = Color.White,
        windowInsets = NavigationBarDefaults.windowInsets,
    ) {
        var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

        navigationItems.forEachIndexed { index, destination ->

            NavigationBarItem(
                selected = selectedDestination == index,
                onClick = {
                    navBackStack.add(destination.route)
                    selectedDestination = index
                },
                icon = {
                    Icon(
                        painter = painterResource(destination.icon),
                        contentDescription = stringResource(destination.label),
                    )
                },
                label = {
                    Body2(stringResource(destination.label))
                },
                colors = NavigationBarItemDefaults.colors().copy(
                    selectedIconColor = CanvasTheme.colorSemantic.backgroundPrimary,
                    selectedTextColor = CanvasTheme.colorSemantic.backgroundPrimary,
                    selectedIndicatorColor = CanvasTheme.colorSemantic.backgroundDefault,
                    unselectedIconColor = CanvasTheme.colorSemantic.textDefault,
                    unselectedTextColor = CanvasTheme.colorSemantic.textDefault,
                ),
            )
        }
    }
}