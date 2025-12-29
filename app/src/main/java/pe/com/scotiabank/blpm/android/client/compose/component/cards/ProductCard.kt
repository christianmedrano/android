package pe.com.scotiabank.blpm.android.client.compose.component.cards

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.scotiabank.canvascore.compose.ui.component.cards.CanvasCardView
import com.scotiabank.canvascore.compose.ui.component.views.CanvasLoadingIndicator
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing10
import com.scotiabank.canvascore.compose.ui.theme.canvasCoreSpacing4
import com.scotiabank.canvaspe.core.R
import com.scotiabank.enhancements.number.ZERO
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import pe.com.scotiabank.blpm.android.client.compose.component.text.Body1
import pe.com.scotiabank.blpm.android.client.compose.component.text.Headline16
import pe.com.scotiabank.blpm.android.client.util.FormatterUtil
import pe.com.scotiabank.blpm.android.client.util.string.EMPTY
import pe.com.scotiabank.blpm.android.domain.entity.app.Currency
import pe.com.scotiabank.blpm.android.domain.util.Constant

/**
 * This added this custom component to be able to display the loading message "Obteniendo saldo"
 **/
@Composable
fun ProductCard(
    modifier: Modifier,
    productName: String,
    currency: Currency,
    availableAmount: Double = Double.ZERO,
    @DrawableRes drawableEnd: Int,
    onClick: () -> Unit,
    isLoadingAmount: Boolean = false,
    isShowAmount: Boolean = true,
) {
    CanvasCardView {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(all = canvasCoreSpacing10),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Headline16(text = productName)
                Amount(
                    isLoadingAmount = isLoadingAmount,
                    isShowAmount = isShowAmount,
                    currency = currency,
                    availableAmount = availableAmount,
                )
            }
            Spacer(modifier = Modifier.weight(weight = Constant.MAX_WEIGHT))
            IconButton(onClick = onClick) {
                Icon(
                    tint = colorResource(id = com.scotiabank.canvascore.R.color.canvascore_dark_blue),
                    painter = painterResource(id = drawableEnd),
                    contentDescription = String.EMPTY
                )
            }
        }
    }
}

@Composable
fun Amount(
    isLoadingAmount: Boolean,
    isShowAmount: Boolean,
    currency: Currency,
    availableAmount: Double,
) {
    if (isLoadingAmount) {
        return LoadingAmount()
    }
    return Body1(
        text = getAvailableAmount(
            isShowAmount = isShowAmount, currency = currency, availableAmount = availableAmount,
        )
    )
}

@Composable
fun LoadingAmount() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        CanvasLoadingIndicator()
        Spacer(modifier = Modifier.width(width = canvasCoreSpacing4))
        Body1(text = stringResource(id = pe.com.scotiabank.blpm.android.client.R.string.dashboard_get_balance))
    }
}

fun getAvailableAmount(isShowAmount: Boolean, currency: Currency, availableAmount: Double): String {
    if (isShowAmount) {
        return getAmountFormatted(currency = currency, availableAmount = availableAmount)
    }
    return currency.symbol + Constant.SPACE_WHITE + Constant.ASTERIX.repeat(n = 6)
}

fun getAmountFormatted(currency: Currency, availableAmount: Double): String {
    val amountFormatted = FormatterUtil.formatWithoutDecimals(
        availableAmount
    )
    return currency.symbol + Constant.SPACE_WHITE + amountFormatted
}

@Preview
@Composable
fun ProductCardCardPreview() {
    BaseScreen {
        ProductCard(
            modifier = Modifier,
            productName = "Cuenta Sueldo",
            drawableEnd = R.drawable.ic_chevron_right,
            availableAmount = 200.00,
            onClick = {},
            currency = Currency.USD,
            isLoadingAmount = true,
            isShowAmount = false,
        )
    }
}