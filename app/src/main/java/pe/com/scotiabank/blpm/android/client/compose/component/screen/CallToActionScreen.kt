package pe.com.scotiabank.blpm.android.client.compose.component.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasButton
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasButtonType
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing18
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing24
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing32
import com.scotiabank.enhancements.text.EMPTY
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import pe.com.scotiabank.blpm.android.client.compose.component.JoyTopAppBar
import pe.com.scotiabank.blpm.android.client.compose.component.TopBarNavigationType
import pe.com.scotiabank.blpm.android.client.compose.component.text.Body2
import pe.com.scotiabank.blpm.android.client.compose.component.text.Headline24

@Composable
fun CallToActionScreen(
    topBar: @Composable () -> Unit = {},
    @DrawableRes imageRes: Int,
    contentTitle: String,
    contentDescription: AnnotatedString,
    contentPadding: PaddingValues = PaddingValues(all = canvasCoreSpacing24),
    buttonsSection: @Composable () -> Unit = {},
) {
    Scaffold(
        topBar = topBar,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        start = contentPadding.calculateStartPadding(LayoutDirection.Ltr),
                        end = contentPadding.calculateEndPadding(LayoutDirection.Ltr),
                        bottom = contentPadding.calculateBottomPadding()
                    ),
            ) {
                buttonsSection()
            }
        }
    ) { scaffoldContentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = scaffoldContentPadding)
                .padding(
                    start = contentPadding.calculateStartPadding(LayoutDirection.Ltr),
                    end = contentPadding.calculateEndPadding(LayoutDirection.Ltr),
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = String.EMPTY
            )

            Spacer(modifier = Modifier.height(canvasCoreSpacing32))
            Headline24(
                text = contentTitle,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(canvasCoreSpacing18))
            Body2(text = contentDescription, textAlign = TextAlign.Center)
        }
    }
}

@Preview
@Composable
private fun Preview() {
    BaseScreen {
        CallToActionScreen(
            topBar = {
                JoyTopAppBar(
                    title = "Title",
                    navigationType = TopBarNavigationType.Back {},
                )
            },
            imageRes = R.drawable.ic_error_list,
            contentTitle = stringResource(R.string.card_reset_pin_generic_error_title),
            contentDescription = AnnotatedString(
                text = stringResource(id = R.string.card_reset_pin_generic_error_description),
            ),
            buttonsSection = {
                CanvasButton(
                    text = stringResource(R.string.retry),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = canvasCoreSpacing24),
                    type = CanvasButtonType.TypeSecondary,
                ) { }
                CanvasButton(
                    text = stringResource(R.string.go_back),
                    modifier = Modifier.fillMaxWidth(),
                ) { }
            }
        )
    }
}