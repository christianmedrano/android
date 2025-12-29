package pe.com.scotiabank.blpm.android.client.compose.base.viewmodel

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventDispatcher @Inject constructor() {

    private val errorEventChannel: Channel<Throwable> = Channel(capacity = Channel.BUFFERED)
    val errorEventFlow: Flow<Throwable> = errorEventChannel.receiveAsFlow()

    fun onError(throwable: Throwable) {
        errorEventChannel.trySend(element = throwable)
    }
}