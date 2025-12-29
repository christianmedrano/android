package pe.com.scotiabank.blpm.android.client.compose.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme

@Composable
fun BaseScreen(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CanvasTheme(darkTheme = isDarkTheme) {
        Surface(
            color = CanvasTheme.colorSemantic.backgroundDefault,
            content = content,
        )
    }
}