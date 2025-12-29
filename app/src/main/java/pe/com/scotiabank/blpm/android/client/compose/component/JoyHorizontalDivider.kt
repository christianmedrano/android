package pe.com.scotiabank.blpm.android.client.compose.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.scotiabank.canvascore.compose.ui.component.previews.ThemePreviews
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing24

@Composable
fun JoyHorizontalDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier,
        color = CanvasTheme.colorSemantic.borderDivider
    )
}

@ThemePreviews
@Composable
private fun Preview() {
    BaseScreen {
        JoyHorizontalDivider(modifier = Modifier.padding(all = canvasCoreSpacing24))
    }
}