package pe.com.scotiabank.blpm.android.client.compose.dashboard.component

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasTextButton
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import pe.com.scotiabank.blpm.android.client.compose.dashboard.shared.ActionsTextButtons
import pe.com.scotiabank.blpm.android.client.newdashboard.products.AllProductsActivity
import pe.com.scotiabank.blpm.android.client.products.dashboard.edit.EditDashboardActivity

@Composable
fun ActionsButtonsForProducts(
    context: Context,
    modifier: Modifier = Modifier,
    actionsTextButtons: List<ActionsTextButtons>,
    onHideAmount: () -> Unit,
    isVisibleAmount: Boolean,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        actionsTextButtons.forEach { action ->
            val iconStart: Int = action.iconStart(isVisible = isVisibleAmount)
            val text: Int = action.text(isVisible = isVisibleAmount)
            CanvasTextButton(
                text = stringResource(id = text),
                iconStart = iconStart,
                onClick = {
                    actionTextButtonClick(
                        action = action,
                        context = context,
                        onHideAmount = onHideAmount,
                    )
                },
            )
        }
    }
}

private fun actionTextButtonClick(
    action: ActionsTextButtons,
    context: Context,
    onHideAmount: () -> Unit
) = when (action) {
    ActionsTextButtons.HIDE_AMOUNT -> onHideAmount()
    ActionsTextButtons.EDIT -> onEditClick(context = context)
    ActionsTextButtons.SEE -> onSeeClick(context = context)
}

private fun onEditClick(context: Context) {
    val intent = Intent(context, EditDashboardActivity::class.java)
    context.startActivity(intent)
}

private fun onSeeClick(context: Context) {
    val intent = Intent(context, AllProductsActivity::class.java)
        .putExtra(AllProductsActivity.PRODUCTS_KEY, arrayListOf<Any>())
    context.startActivity(intent)
}

@Preview
@Composable
fun ActionsButtonsForProductsPreview() {
    val context: Context = LocalContext.current
    BaseScreen {
        ActionsButtonsForProducts(
            modifier = Modifier.fillMaxSize(),
            actionsTextButtons = ActionsTextButtons.entries,
            onHideAmount = {},
            isVisibleAmount = false,
            context = context,
        )
    }
}