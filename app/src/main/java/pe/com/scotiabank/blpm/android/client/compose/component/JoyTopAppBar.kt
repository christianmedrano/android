package pe.com.scotiabank.blpm.android.client.compose.component

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.annotation.DrawableRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.core.view.WindowInsetsControllerCompat
import com.scotiabank.canvascore.compose.ui.component.previews.ThemePreviews
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreRadius0
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing32
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing4
import com.scotiabank.enhancements.text.EMPTY
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.compose.util.applyIf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JoyTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    topBarType: TopBarType = TopBarType.Default(),
    navigationType: TopBarNavigationType = TopBarNavigationType.NoAction,
    actions: @Composable RowScope.() -> Unit = {},
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
) {
    val activity: Activity? = LocalActivity.current
    val windowController: WindowInsetsControllerCompat? = remember {
        if (activity == null) return@remember null
        WindowInsetsControllerCompat(activity.window, activity.window.decorView)
    }
    when (topBarType) {
        is TopBarType.Default -> windowController?.isAppearanceLightStatusBars = !isSystemInDarkTheme()
        is TopBarType.Singular -> windowController?.isAppearanceLightStatusBars = false
        is TopBarType.NoSingular -> windowController?.isAppearanceLightStatusBars = false
        is TopBarType.Other -> windowController?.isAppearanceLightStatusBars = topBarType.isLightStatusBars
    }

    TopAppBar(
        title = {
            if (title.isNotBlank()) {
                Text(
                    text = title,
                    style = CanvasTheme.typographyComponent.topAppBarTextStyle,
                )
            }
        },
        modifier = modifier.applyIf(topBarType.elevation) {
            shadow(
                elevation = canvasCoreSpacing4,
                spotColor = MaterialTheme.colorScheme.onPrimaryContainer,
                shape = RoundedCornerShape(canvasCoreRadius0),
            )
        },
        navigationIcon = {
            when (navigationType) {
                is TopBarNavigationType.Back -> NavigationIcon(
                    iconRes = com.scotiabank.canvascore.R.drawable.canvascore_icon_back,
                    onClick = navigationType.onClick
                )
                is TopBarNavigationType.Close -> NavigationIcon(
                    iconRes = com.scotiabank.canvascore.R.drawable.canvascore_bottomsheet_close,
                    onClick = navigationType.onClick
                )
                is TopBarNavigationType.Other -> NavigationIcon(
                    iconRes = navigationType.navigationIconRes,
                    onClick = navigationType.onClick
                )
                is TopBarNavigationType.NoAction -> {}
            }
        },
        actions = actions,
        windowInsets = windowInsets,
        colors = when (topBarType) {
            is TopBarType.Default -> TopAppBarDefaults.topAppBarColors().copy(
                containerColor = CanvasTheme.colorSemantic.backgroundDefault,
            )
            is TopBarType.Singular -> TopAppBarDefaults.topAppBarColors().copy(
                containerColor = colorResource(R.color.segment_background_color_singular),
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White,
            )
            is TopBarType.NoSingular -> TopAppBarDefaults.topAppBarColors().copy(
                containerColor = colorResource(R.color.segment_background_color_no_singular),
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White,
            )
            is TopBarType.Other -> TopAppBarDefaults.topAppBarColors().copy(
                containerColor = topBarType.containerColor,
                navigationIconContentColor = topBarType.navigationIconContentColor,
                titleContentColor = topBarType.titleContentColor,
                actionIconContentColor = topBarType.actionIconContentColor,
            )
        },
    )
}

@Composable
private fun NavigationIcon(@DrawableRes iconRes: Int, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = String.EMPTY,
        )
    }
}

sealed class TopBarType(val elevation: Boolean) {

    class Default(showElevation: Boolean = true) : TopBarType(showElevation)

    object Singular : TopBarType(elevation = false)

    object NoSingular : TopBarType(elevation = false)

    class Other(
        val containerColor: Color,
        val navigationIconContentColor: Color,
        val titleContentColor: Color,
        val actionIconContentColor: Color,
        val isLightStatusBars: Boolean,
        showElevation: Boolean,
    ) : TopBarType(showElevation)
}

sealed class TopBarNavigationType {

    class Back(val onClick: () -> Unit) : TopBarNavigationType()

    class Close(val onClick: () -> Unit) : TopBarNavigationType()

    object NoAction : TopBarNavigationType()

    class Other(
        @DrawableRes val navigationIconRes: Int,
        val onClick: () -> Unit,
    ) : TopBarNavigationType()
}

@ThemePreviews
@Composable
private fun Preview() {
    BaseScreen {
        Column {
            JoyTopAppBar(
                title = "Default Top Bar",
                navigationType = TopBarNavigationType.Back(onClick = {}),
            )

            Spacer(modifier = Modifier.height(canvasCoreSpacing32))

            JoyTopAppBar(
                title = "Singular Top Bar",
                topBarType = TopBarType.Singular,
                navigationType = TopBarNavigationType.Back(onClick = {}),
            )

            Spacer(modifier = Modifier.height(canvasCoreSpacing32))

            JoyTopAppBar(
                title = "No Singular Top Bar",
                topBarType = TopBarType.NoSingular,
                navigationType = TopBarNavigationType.Close(onClick = {}),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            painter = painterResource(R.drawable.ic_help),
                            contentDescription = String.EMPTY
                        )
                    }
                }
            )
        }
    }
}