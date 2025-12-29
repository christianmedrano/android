package pe.com.scotiabank.blpm.android.client.compose.dashboard.person.home

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scotiabank.enhancements.text.EMPTY
import pe.com.scotiabank.blpm.android.analytics.factories.qrpayment.QRAnalyticsConstant
import pe.com.scotiabank.blpm.android.client.compose.component.JoyTopAppBar
import pe.com.scotiabank.blpm.android.client.compose.component.TopBarNavigationType
import pe.com.scotiabank.blpm.android.client.compose.component.TopBarType
import pe.com.scotiabank.blpm.android.client.qrpayment.generalaccess.QRGeneralAccessActivity
import pe.com.scotiabank.blpm.android.client.util.isFP
import pe.com.scotiabank.blpm.android.ui.R.drawable

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val contentOption = uiState.value.contentOption
    val context: Context = LocalContext.current

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            JoyTopAppBar(
                title = String.EMPTY,
                modifier = Modifier
                    .fillMaxWidth(),
                topBarType = TopBarType.Default(),
                navigationType = TopBarNavigationType.Other(
                    navigationIconRes = drawable.ic_logo,
                    onClick = {}
                ),
                actions = {
                    IconButton(
                        onClick = {
                            val intent = Intent(context, QRGeneralAccessActivity::class.java)
                                .putExtra(QRGeneralAccessActivity.PREVIOUS_SECTION, QRAnalyticsConstant.MY_ACCOUNTS)
                                .putExtra(QRGeneralAccessActivity.TO_SCAN, viewModel.appModel.profile.isFP())
                            context.startActivity(intent)
                        }
                    ) {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(drawable.ic_il_qr),
                            contentDescription = String.EMPTY,
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        HomeContent(
            paddings = paddingValues,
            contentOption = contentOption,
            changeContentOption = { viewModel.changeContent() }
        )
    }
}