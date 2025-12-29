package pe.com.scotiabank.blpm.android.client.compose.dashboard.person

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import pe.com.scotiabank.blpm.android.client.app.AppModel
import pe.com.scotiabank.blpm.android.client.compose.dashboard.person.navigation.NavigationItem
import pe.com.scotiabank.blpm.android.client.templates.FeatureTemplate
import pe.com.scotiabank.blpm.android.client.util.TemplatesUtil
import pe.com.scotiabank.blpm.android.client.util.TemplatesUtil.getFeature
import pe.com.scotiabank.blpm.android.client.util.TemplatesUtil.getOperation
import javax.inject.Inject
import kotlin.enums.EnumEntries

@HiltViewModel
class PersonDashboardViewModel @Inject constructor() : ViewModel() {

    @Inject
    lateinit var appModel: AppModel

    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private fun getFeatureTemplate(): FeatureTemplate = getFeature(
            navigation = appModel.navigationTemplate,
            name = TemplatesUtil.NAVIGATION_KEY,
            )

    fun getNavigationItems() {
        val allItems: EnumEntries<NavigationItem> = NavigationItem.entries
        val visibleItems: List<NavigationItem> = allItems.filter { navigationItem ->
                getOperation(feature = getFeatureTemplate(), name = navigationItem.key).isVisible
        }
        _uiState.update { state -> state.copy(navigationItems = visibleItems) }
    }
}