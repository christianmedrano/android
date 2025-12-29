package pe.com.scotiabank.blpm.android.client.compose.util

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.util.Function
import dagger.hilt.android.EntryPointAccessors
import pe.com.scotiabank.blpm.android.client.base.module.AnalyticsProvider
import pe.com.scotiabank.blpm.android.client.base.operation.currencyamount.CurrencyFormatter
import pe.com.scotiabank.blpm.android.client.util.FormatterUtil

@Stable
@Composable
fun Modifier.applyIf(
    condition: Boolean,
    modifier: @Composable Modifier.() -> Modifier,
): Modifier = if (condition) this.then(other = modifier()) else this

@Composable
fun rememberAnalyticsProvider(): AnalyticsProvider {
    val context: Context = LocalContext.current
    return remember(key1 = context) { EntryPointAccessors.fromApplication(context) }
}

@Composable
fun rememberCurrencyFormatter(): CurrencyFormatter = remember {
    CurrencyFormatter(formatting = Function(function = FormatterUtil::format))
}