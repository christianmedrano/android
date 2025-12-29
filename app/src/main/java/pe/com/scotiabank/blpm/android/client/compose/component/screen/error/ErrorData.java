package pe.com.scotiabank.blpm.android.client.compose.component.screen.error

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import pe.com.scotiabank.blpm.android.client.base.calltoaction.CallToAction

sealed class ErrorData(
        @DrawableRes val imageRes: Int,
        val callToActions: List<CallToAction>,
        ) {

    class DynamicParams(
            @DrawableRes imageRes: Int,
            val title: String,
            val description: String,
            callToActions: List<CallToAction>,
            ) : ErrorData(imageRes = imageRes, callToActions = callToActions) {

        @Composable
        override fun getTitle() = title

        @Composable
        override fun getDescription(): String = description
    }

    class ResourceParams(
            @DrawableRes imageRes: Int,
            @StringRes val titleRes: Int,
            @StringRes val descriptionRes: Int,
            callToActions: List<CallToAction>,
            ) : ErrorData(imageRes = imageRes, callToActions = callToActions) {

        @Composable
        override fun getTitle(): String = stringResource(id = titleRes)

        @Composable
        override fun getDescription(): String = stringResource(id = descriptionRes)
    }

    @Composable
    abstract fun getTitle(): String

    @Composable
    abstract fun getDescription(): String
}