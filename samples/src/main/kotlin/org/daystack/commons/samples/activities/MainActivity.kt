package org.daystack.commons.samples.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import org.daystack.commons.activities.BaseSimpleActivity
import org.daystack.commons.activities.ManageBlockedNumbersActivity
import org.daystack.commons.compose.extensions.DEVELOPER_PLAY_STORE_URL
import org.daystack.commons.compose.extensions.FAKE_VERSION_APP_LABEL
import org.daystack.commons.compose.extensions.appLaunchedCompose
import org.daystack.commons.compose.extensions.enableEdgeToEdgeSimple
import org.daystack.commons.compose.extensions.onEventValue
import org.daystack.commons.compose.theme.AppThemeSurface
import org.daystack.commons.dialogs.ConfirmationDialog
import org.daystack.commons.extensions.launchMoreAppsFromUsIntent
import org.daystack.commons.extensions.launchViewIntent
import org.daystack.commons.helpers.LICENSE_AUTOFITTEXTVIEW
import org.daystack.commons.models.FAQItem
import org.daystack.commons.samples.BuildConfig
import org.daystack.commons.samples.R
import org.daystack.commons.samples.screens.MainScreen

class MainActivity : BaseSimpleActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appLaunchedCompose(BuildConfig.APPLICATION_ID)
        enableEdgeToEdgeSimple()
        setContent {
            AppThemeSurface {
                val showMoreApps = onEventValue {
                    resources.getBoolean(org.daystack.commons.R.bool.is_google_play_build)
                }

                MainScreen(
                    openColorCustomization = ::startCustomizationActivity,
                    manageBlockedNumbers = {
                        startActivity(Intent(this@MainActivity, ManageBlockedNumbersActivity::class.java))
                    },
                    showComposeDialogs = {
                        startActivity(Intent(this@MainActivity, TestDialogActivity::class.java))
                    },
                    openTestButton = {
                        ConfirmationDialog(
                            this@MainActivity,
                            FAKE_VERSION_APP_LABEL,
                            positive = org.daystack.commons.R.string.ok,
                            negative = 0
                        ) {
                            launchViewIntent(DEVELOPER_PLAY_STORE_URL)
                        }
                    },
                    showMoreApps = showMoreApps,
                    openAbout = ::launchAbout,
                    moreAppsFromUs = ::launchMoreAppsFromUsIntent
                )
            }
        }
    }

    private fun launchAbout() {
        val licenses = LICENSE_AUTOFITTEXTVIEW

        val faqItems = arrayListOf(
            FAQItem(org.daystack.commons.R.string.faq_1_title_commons, org.daystack.commons.R.string.faq_1_text_commons),
            FAQItem(org.daystack.commons.R.string.faq_1_title_commons, org.daystack.commons.R.string.faq_1_text_commons),
            FAQItem(org.daystack.commons.R.string.faq_4_title_commons, org.daystack.commons.R.string.faq_4_text_commons)
        )

        if (resources.getBoolean(org.daystack.commons.R.bool.is_google_play_build)) {
            faqItems.add(FAQItem(org.daystack.commons.R.string.faq_2_title_commons, org.daystack.commons.R.string.faq_2_text_commons))
            faqItems.add(FAQItem(org.daystack.commons.R.string.faq_6_title_commons, org.daystack.commons.R.string.faq_6_text_commons))
        }

        startAboutActivity(
            appNameId = R.string.commons_app_name,
            licenseMask = licenses,
            versionName = BuildConfig.VERSION_NAME,
            faqItems = faqItems,
            showFAQBeforeMail = true,
        )
    }

    override fun getAppLauncherName() = getString(R.string.commons_app_name)

    override fun getAppIconIDs() = arrayListOf(
        R.mipmap.ic_launcher_red,
        R.mipmap.ic_launcher_pink,
        R.mipmap.ic_launcher_purple,
        R.mipmap.ic_launcher_deep_purple,
        R.mipmap.ic_launcher_indigo,
        R.mipmap.ic_launcher_blue,
        R.mipmap.ic_launcher_light_blue,
        R.mipmap.ic_launcher_cyan,
        R.mipmap.ic_launcher_teal,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher_light_green,
        R.mipmap.ic_launcher_lime,
        R.mipmap.ic_launcher_yellow,
        R.mipmap.ic_launcher_amber,
        R.mipmap.ic_launcher_orange,
        R.mipmap.ic_launcher_deep_orange,
        R.mipmap.ic_launcher_brown,
        R.mipmap.ic_launcher_blue_grey,
        R.mipmap.ic_launcher_grey_black
    )

    override fun getRepositoryName() = "General-Discussion"
}
