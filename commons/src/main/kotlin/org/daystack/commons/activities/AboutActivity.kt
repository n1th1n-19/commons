package org.daystack.commons.activities

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.Intent.ACTION_SEND
import android.content.Intent.ACTION_SENDTO
import android.content.Intent.EXTRA_EMAIL
import android.content.Intent.EXTRA_SUBJECT
import android.content.Intent.EXTRA_TEXT
import android.content.Intent.createChooser
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.core.net.toUri
import org.daystack.commons.R
import org.daystack.commons.compose.alert_dialog.rememberAlertDialogState
import org.daystack.commons.compose.extensions.enableEdgeToEdgeSimple
import org.daystack.commons.compose.screens.AboutScreen
import org.daystack.commons.compose.screens.AboutSection
import org.daystack.commons.compose.screens.HelpUsSection
import org.daystack.commons.compose.screens.OtherSection
import org.daystack.commons.compose.screens.SocialSection
import org.daystack.commons.compose.theme.AppThemeSurface
import org.daystack.commons.dialogs.ConfirmationAdvancedAlertDialog
import org.daystack.commons.extensions.baseConfig
import org.daystack.commons.extensions.launchViewIntent
import org.daystack.commons.extensions.showErrorToast
import org.daystack.commons.extensions.toast
import org.daystack.commons.helpers.APP_FAQ
import org.daystack.commons.helpers.APP_ICON_IDS
import org.daystack.commons.helpers.APP_LAUNCHER_NAME
import org.daystack.commons.helpers.APP_LICENSES
import org.daystack.commons.helpers.APP_NAME
import org.daystack.commons.helpers.APP_PACKAGE_NAME
import org.daystack.commons.helpers.APP_REPOSITORY_NAME
import org.daystack.commons.helpers.APP_VERSION_NAME
import org.daystack.commons.helpers.SHOW_FAQ_BEFORE_MAIL
import org.daystack.commons.models.FAQItem

class AboutActivity : BaseComposeActivity() {
    private val appName get() = intent.getStringExtra(APP_NAME) ?: ""

    private var firstVersionClickTS = 0L
    private var clicksSinceFirstClick = 0

    companion object {
        private const val EASTER_EGG_TIME_LIMIT = 3000L
        private const val EASTER_EGG_REQUIRED_CLICKS = 7
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            AppThemeSurface {
                val showGithubRelations = showGithubRelations()
                AboutScreen(
                    goBack = ::finish,
                    helpUsSection = {
                        HelpUsSection(
                            onContributorsClick = ::onContributorsClick
                        )
                    },
                    aboutSection = {
                        val setupFAQ = showFAQ()
                        AboutSection(
                            setupFAQ = setupFAQ,
                            setupKnownIssues = showGithubRelations,
                            onFAQClick = ::launchFAQActivity,
                            onKnownIssuesClick = ::launchIssueTracker,
                            onBasedOnClick = ::onBasedOnClick
                        )
                    },
                    socialSection = {
                        SocialSection(
                            onGithubClick = ::onGithubClick
                        )
                    }
                ) {
                    val (versionName, packageName) = getPackageInfo()
                    OtherSection(
                        onPrivacyPolicyClick = ::onPrivacyPolicyClick,
                        onLicenseClick = ::onLicenseClick,
                        versionName = versionName,
                        packageName = packageName,
                        onVersionClick = ::onVersionClick
                    )
                }
            }
        }
    }

    private fun getGithubUrl(): String {
        return "https://github.com/n1th1n-19/${intent.getStringExtra(APP_REPOSITORY_NAME)}"
    }

    @Composable
    private fun showFAQ() =
        remember { !(intent.getSerializableExtra(APP_FAQ) as? ArrayList<FAQItem>).isNullOrEmpty() }

    @Composable
    private fun showGithubRelations() =
        remember { !intent.getStringExtra(APP_REPOSITORY_NAME).isNullOrEmpty() }

    @Composable
    private fun getPackageInfo(): Pair<String, String> {
        val versionName = remember { intent.getStringExtra(APP_VERSION_NAME) ?: "" }
        val packageName = remember { intent.getStringExtra(APP_PACKAGE_NAME) ?: "" }

        val fullVersion = stringResource(R.string.version_placeholder, versionName)
        return Pair(fullVersion, packageName)
    }

    private fun launchFAQActivity() {
        val faqItems = intent.getSerializableExtra(APP_FAQ) as ArrayList<FAQItem>
        Intent(applicationContext, FAQActivity::class.java).apply {
            putExtra(
                APP_ICON_IDS,
                intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList<String>()
            )
            putExtra(APP_LAUNCHER_NAME, intent.getStringExtra(APP_LAUNCHER_NAME) ?: "")
            putExtra(APP_FAQ, faqItems)
            startActivity(this)
        }
    }

    private fun launchIssueTracker() {
        launchViewIntent(
            "${getGithubUrl()}/issues?q=is:open+is:issue+label:bug"
        )
    }

    private fun onContributorsClick() {
        val intent = Intent(applicationContext, ContributorsActivity::class.java)
        startActivity(intent)
    }

    private fun onGithubClick() {
        launchViewIntent(getGithubUrl())
    }

    private fun onBasedOnClick() {
        launchViewIntent(getString(R.string.based_on_fossify_url))
    }

    private fun onPrivacyPolicyClick() {
        launchViewIntent(getGithubUrl())
    }

    private fun onLicenseClick() {
        Intent(applicationContext, LicenseActivity::class.java).apply {
            putExtra(
                APP_ICON_IDS,
                intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList<String>()
            )
            putExtra(APP_LAUNCHER_NAME, intent.getStringExtra(APP_LAUNCHER_NAME) ?: "")
            putExtra(APP_LICENSES, intent.getLongExtra(APP_LICENSES, 0))
            startActivity(this)
        }
    }

    private fun onVersionClick() {
        if (firstVersionClickTS == 0L) {
            firstVersionClickTS = System.currentTimeMillis()
            Handler(Looper.getMainLooper()).postDelayed({
                firstVersionClickTS = 0L
                clicksSinceFirstClick = 0
            }, EASTER_EGG_TIME_LIMIT)
        }

        clicksSinceFirstClick++
        if (clicksSinceFirstClick >= EASTER_EGG_REQUIRED_CLICKS) {
            toast(R.string.hello)
            firstVersionClickTS = 0L
            clicksSinceFirstClick = 0
        }
    }
}
