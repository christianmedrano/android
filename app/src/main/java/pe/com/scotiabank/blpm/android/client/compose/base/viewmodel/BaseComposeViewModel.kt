package pe.com.scotiabank.blpm.android.client.compose.base.viewmodel

import androidx.core.util.Consumer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.crashlytics.FirebaseCrashlytics
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import pe.com.scotiabank.blpm.android.client.base.analytics.AnalyticEvent
import pe.com.scotiabank.blpm.android.client.base.analytics.AnalyticEventData
import pe.com.scotiabank.blpm.android.client.base.analytics.EmptyAnalyticConsumer
import pe.com.scotiabank.blpm.android.data.exception.FinishedSessionException
import pe.com.scotiabank.blpm.android.data.exception.ForceUpdateException

open class BaseComposeViewModel(
    private val eventDispatcher: EventDispatcher,
    private val analyticModel: Consumer<AnalyticEventData<*>> = EmptyAnalyticConsumer,
) : ViewModel() {

    protected fun tryExecute(
        onError: (Throwable) -> Unit = {},
        block: suspend () -> Unit,
    ): Job = viewModelScope.launch {
        try {
            block()
        } catch (throwable: Throwable) {
            FirebaseCrashlytics.getInstance().recordException(throwable)
            when (throwable) {
                is FinishedSessionException -> eventDispatcher.onError(throwable)
                is ForceUpdateException -> eventDispatcher.onError(throwable)
                else -> onError(throwable)
            }
        }
    }

    protected fun sendAnalyticEvent(event: AnalyticEvent, data: Map<String, Any> = emptyMap()) {
        val eventData = AnalyticEventData(event, data)
        analyticModel.accept(value = eventData)
    }
}