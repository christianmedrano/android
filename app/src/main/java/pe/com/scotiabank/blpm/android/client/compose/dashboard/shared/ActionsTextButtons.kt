package pe.com.scotiabank.blpm.android.client.compose.dashboard.shared

import pe.com.scotiabank.blpm.android.client.R
import pe.com.scotiabank.blpm.android.client.newdashboard.DashboardType
import pe.com.scotiabank.blpm.android.client.util.TemplatesUtil


enum class ActionsTextButtons(
    val key: String,
    val dashboardType: List<DashboardType>,
) {

    HIDE_AMOUNT(
        key = TemplatesUtil.PRODUCTS_DISPLAY_KEY,
        dashboardType = listOf(DashboardType.PERSONAL, DashboardType.BUSINESS),
    ) {
        override fun text(isVisible: Boolean): Int = when {
            isVisible -> R.string.hide_amount
            else -> R.string.show_amount
        }

        override fun iconStart(isVisible: Boolean): Int = when {
            isVisible -> com.scotiabank.icons.functional.R.drawable.ic_show_hide_hide_dark_blue_18
            else -> com.scotiabank.icons.functional.R.drawable.ic_show_hide_show_dark_blue_18
        }

    },
    EDIT(
        key = TemplatesUtil.PRODUCTS_EDIT_KEY,
        dashboardType = listOf(DashboardType.PERSONAL),
    ) {
        override fun text(
            isVisible: Boolean,
        ): Int = R.string.dashboard_accessibility_press_to_edit_your_accounts

        override fun iconStart(
            isVisible: Boolean,
        ): Int = com.scotiabank.icons.functional.R.drawable.ic_edit_dark_blue_18
    },
    SEE(
        key = TemplatesUtil.PRODUCTS_LIST_KEY,
        dashboardType = listOf(DashboardType.PERSONAL, DashboardType.BUSINESS),
    ) {
        override fun text(
            isVisible: Boolean,
        ): Int = R.string.dashboard_see_my_accounts

        override fun iconStart(
            isVisible: Boolean,
        ): Int = com.scotiabank.icons.functional.R.drawable.ic_wallet_dark_blue_18
    };

    abstract fun text(isVisible: Boolean): Int
    abstract fun iconStart(isVisible: Boolean): Int
}