package pe.com.scotiabank.blpm.android.client.compose.main

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.google.firebase.crashlytics.FirebaseCrashlytics
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import pe.com.scotiabank.blpm.android.client.base.BaseActivity
import pe.com.scotiabank.blpm.android.client.base.carrier.CarrierOfActivityDestination
import pe.com.scotiabank.blpm.android.client.base.carrier.destinationCarrierOf
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.BaseNavDisplay
import pe.com.scotiabank.blpm.android.client.compose.base.navigation.Navigator
import pe.com.scotiabank.blpm.android.client.compose.base.viewmodel.EventDispatcher
import pe.com.scotiabank.blpm.android.client.compose.component.BaseScreen
import javax.inject.Inject

@AndroidEntryPoint
class MainComposeActivity : BaseActivity() {

    @Inject
    lateinit var eventDispatcher: EventDispatcher

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        observeEventDispatcher()

        val startDestination: ComposeDestination = getStartDestination()

        setContent {
            val isDarkTheme: Boolean = isSystemInDarkTheme()
            WindowInsetsControllerCompat(window, window.decorView).apply {
                isAppearanceLightStatusBars = !isDarkTheme
                isAppearanceLightNavigationBars = !isDarkTheme
            }

            val navBackStack: NavBackStack<NavKey> = rememberNavBackStack(startDestination)
            val navigator = Navigator(
                    navBackStack = navBackStack,
                    closeActivity = ::finish,
                    restartInactivityTimer = appModel::startInactivityTimer,
            )

            BaseScreen(isDarkTheme = isDarkTheme) {
                BaseNavDisplay(
                        navBackStack = navBackStack,
                        entryProvider = mainNavProvider(navigator),
                        goBack = navigator::goBack,
                        )
            }
        }
    }

    private fun observeEventDispatcher() = lifecycleScope.launch {
        repeatOnLifecycle(state = Lifecycle.State.STARTED) {
            eventDispatcher.errorEventFlow.collect(collector = ::showErrorMessage)
        }
    }

    private fun getStartDestination(): ComposeDestination = try {
        val jsonString: String = intent
                ?.getStringExtra(DESTINATION_KEY)
                ?: return ComposeDestination.Default
        json.decodeFromString(string = jsonString)
    } catch (throwable: Throwable) {
        FirebaseCrashlytics.getInstance().recordException(throwable)
        ComposeDestination.Default
    }

    companion object {
        private const val DESTINATION_KEY = "DESTINATION_KEY"

        private val json: Json
        get() = Json {
            encodeDefaults = true
            classDiscriminator = "_class_"
        }

        fun destinationCarrier(destination: ComposeDestination): CarrierOfActivityDestination {
            return destinationCarrierOf(MainComposeActivity::class.java) {
                DESTINATION_KEY to json.encodeToString(value = destination)
            }
        }
    }
}