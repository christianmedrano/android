package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasPillButton
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasPillButtonType
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.compose.component.text.Body1
import pe.com.scotiabank.blpm.android.client.compose.component.text.Body2
import pe.com.scotiabank.blpm.android.client.util.string.EMPTY

@Composable
fun ErrorScreenProducts() {

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Image(
            painter = painterResource(R.drawable.ic_custom_error),
            contentDescription = String.EMPTY
        )

        Spacer(Modifier.height(CanvasTheme.shapeSemantic.space500))

        Body1(
            text = stringResource(R.string.error_something_happened),
        )

        Spacer(Modifier.height(CanvasTheme.shapeSemantic.space200))

        Body2(
            text = stringResource(R.string.error_cant_show_info),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(CanvasTheme.shapeSemantic.space500))

        CanvasPillButton(
            text = stringResource(R.string.error_button_try_again),
            pillType = CanvasPillButtonType.TypeSecondaryError,
            onClick = {
                //pending code
            }
        )
    }
}