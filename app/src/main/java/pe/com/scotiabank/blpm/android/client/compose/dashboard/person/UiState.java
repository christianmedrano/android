package pe.com.scotiabank.blpm.android.client.compose.dashboard.person

import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation.NavigationItem

data class UiState(
        val isLoading: Boolean = false,
        val navigationItems: List<NavigationItem> = emptyList(),
        val isError: Boolean = false,
        )