package pe.com.scotiabank.blpm.android.client.compose.dashboard.person

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import pe.com.scotiabank.blpm.android.client.base.BaseActivity
import pe.com.scotiabank.blpm.android.client.compose.base.viewmodel.EventDispatcher
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import javax.inject.Inject

@AndroidEntryPoint
class DashboardActivity : BaseActivity() {

    @Inject
    lateinit var eventDispatcher: EventDispatcher

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        observeEventDispatcher()

        setContent {
            val isDarkTheme: Boolean = isSystemInDarkTheme()
            WindowInsetsControllerCompat(window, window.decorView).apply {
                isAppearanceLightStatusBars = !isDarkTheme
                isAppearanceLightNavigationBars = !isDarkTheme
            }

            BaseScreen(isDarkTheme = isDarkTheme) {
                PersonDashboardScreen(restartInactivityTimer = appModel::startInactivityTimer)
            }
        }
    }

    private fun observeEventDispatcher() = lifecycleScope.launch {
        repeatOnLifecycle(state = Lifecycle.State.STARTED) {
            eventDispatcher.errorEventFlow.collect(collector = ::showErrorMessage)
        }
    }
}