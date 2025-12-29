package pe.com.scotiabank.blpm.android.client.compose.main

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasButton
import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.compose.component.screen.CallToActionScreen

@Composable
fun DefaultScreen(goBack: () -> Unit) {
    CallToActionScreen(
        imageRes = R.drawable.ic_error_list,
        contentTitle = stringResource(R.string.card_reset_pin_generic_error_title),
        contentDescription = AnnotatedString(
            text = stringResource(id = R.string.card_reset_pin_generic_error_description)
        ),
        buttonsSection = {
            CanvasButton(
                text = stringResource(R.string.go_back),
                modifier = Modifier.fillMaxWidth(),
                onClick = goBack
            )
        }
    )
}