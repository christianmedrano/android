package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import pe.com.scotiabank.blpm.android.client.app.AppModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(): ViewModel() {

    @Inject
    lateinit var appModel: AppModel

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun changeContent() {
        if (_uiState.value.contentOption == ContentOption.PRODUCTS) {
            _uiState.value = _uiState.value.copy(contentOption = ContentOption.OPERATIONS)
            return
        }
        _uiState.value = _uiState.value.copy(contentOption = ContentOption.PRODUCTS)
    }
}