package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home.products

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProductsSubScreen(viewModel: ProductViewModel = hiltViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val error: Boolean = uiState.isError

    if (error) {
        ErrorScreenProducts()
        return
    }
    ProductsContent()
}