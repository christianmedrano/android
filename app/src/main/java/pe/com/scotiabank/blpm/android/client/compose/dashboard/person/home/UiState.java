package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home

data class UiState(
        val isError: Boolean = false,
        val isLoading: Boolean = false,
        val contentOption: ContentOption = ContentOption.PRODUCTS
)