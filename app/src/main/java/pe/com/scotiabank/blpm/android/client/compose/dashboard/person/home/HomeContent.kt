package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.component.ChipsContentOptions
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.operations.OperationsSubScreen
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.products.ProductsSubScreen

@Composable
fun HomeContent(
    paddings: PaddingValues,
    contentOption: ContentOption,
    changeContentOption: () -> Unit,
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddings),
    ) {
        item {
            ChipsContentOptions(
                contentOption = contentOption,
                changeContentOption = changeContentOption
            )
        }
        item {
            if (contentOption == ContentOption.PRODUCTS) {
                ProductsSubScreen()
                return@item
            }
            OperationsSubScreen()
        }
    }
}