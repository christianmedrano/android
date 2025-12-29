package pe.com.scotiabank.blpm.android.client.compose.component.screen.error

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasButton
import com.scotiabank.canvascore.compose.ui.component.previews.ThemePreviews
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing24
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.base.calltoaction.CallToAction
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import pe.com.scotiabank.blpm.android.client.compose.component.JoyTopAppBar
import pe.com.scotiabank.blpm.android.client.compose.component.TopBarNavigationType
import pe.com.scotiabank.blpm.android.client.compose.component.screen.CallToActionScreen

@Composable
fun ErrorFullScreen(
    topBarTitle: String,
    errorData: ErrorData,
    onCreateScreen: () -> Unit = {},
    goBack: () -> Unit = {},
    onCallToActionClick: (callToActionId: Long, analyticLabel: String) -> Unit = { _, _ -> },
    topBar: @Composable () -> Unit = { DefaultTopBar(topBarTitle, goBack) },
    contentPadding: PaddingValues = PaddingValues(all = canvasCoreSpacing24),
) {

    LaunchedEffect(key1 = Unit) { onCreateScreen() }

    BackHandler(onBack = goBack)

    CallToActionScreen(
        topBar = topBar,
        imageRes = errorData.imageRes,
        contentTitle = errorData.getTitle(),
        contentDescription = AnnotatedString(text = errorData.getDescription()),
        contentPadding = contentPadding,
        buttonsSection = {
            errorData.callToActions.forEach { callToAction ->
                CanvasButton(
                    text = stringResource(id = callToAction.buttonLabel),
                    modifier = Modifier.fillMaxWidth(),
                    type = callToAction.composeType,
                    onClick = {
                        onCallToActionClick(callToAction.id, callToAction.analyticLabel)
                    }
                )
            }
        },
    )
}

@Composable
private fun DefaultTopBar(topBarTitle: String, goBack: () -> Unit) {
    JoyTopAppBar(
        title = topBarTitle,
        navigationType = TopBarNavigationType.Back(onClick = goBack),
    )
}

@ThemePreviews
@Composable
private fun Preview() {
    BaseScreen {
        ErrorFullScreen(
            topBarTitle = "Screen title",
            errorData = ErrorData.ResourceParams(
                imageRes = R.drawable.ic_error_list,
                titleRes = R.string.card_reset_pin_generic_error_title,
                descriptionRes = R.string.card_reset_pin_generic_error_description,
                callToActions = listOf(CallToAction.UNDERSTOOD_PRIMARY)
            ),
        )
    }
}