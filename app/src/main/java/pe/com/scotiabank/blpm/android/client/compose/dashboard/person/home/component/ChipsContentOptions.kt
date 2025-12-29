package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.scotiabank.canvascore.compose.ui.component.selectors.CanvasChoiceChips
import com.scotiabank.canvascore.compose.ui.component.selectors.CanvasChoiceChipsParams
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.ContentOption
import pe.com.scotiabank.blpm.android.client.util.string.EMPTY

@Composable
fun ChipsContentOptions(contentOption: ContentOption, changeContentOption: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = CanvasTheme.shapeSemantic.space200),
        verticalAlignment = Alignment.Top,
    ) {

        val list: List<String> = ContentOption.entries.map { stringResource(it.title) }

        /**
         * CanvasChoiceChips component internally contains a label, which display a space at the top
         * Modifier.offset(y = (-25).dp) corrects the space above
         **/
        CanvasChoiceChips(
            modifier = Modifier.offset(y = (-25).dp),
            stringItems = list,
            labelParams = CanvasChoiceChipsParams.LabelParams(
                text = String.EMPTY
            ),
            defaultSelectedIndex = contentOption.ordinal,
            defaultChecked = false,
            onSelectionChange = { changeIndicator: Int , title: String ->
                changeContentOption()
            }
        )
    }
}