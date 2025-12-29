package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home

import androidx.annotation.StringRes
import pe.com.scotiabank.blpm.android.client.R

enum class ContentOption(@StringRes val title: Int) {

    PRODUCTS(
        title = R.string.my_products
    ),
    OPERATIONS(
        title = R.string.operations
    )
}