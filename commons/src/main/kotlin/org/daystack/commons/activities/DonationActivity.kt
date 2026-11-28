package org.daystack.commons.activities

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import org.daystack.commons.R
import org.daystack.commons.compose.extensions.enableEdgeToEdgeSimple
import org.daystack.commons.compose.screens.DonationScreen
import org.daystack.commons.compose.theme.AppThemeSurface
import org.daystack.commons.extensions.openWebsiteIntent
import org.daystack.commons.extensions.toast
import org.daystack.commons.models.Donation

class DonationActivity : BaseComposeActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            val clipboardManager = LocalClipboardManager.current
            AppThemeSurface {
                DonationScreen(
                    donationOptions = DonationPlatforms,
                    cryptoAddresses = CryptoAddresses,
                    goBack = ::finish,
                    openWebsite = ::openWebsiteIntent,
                    copyToClipboard = {
                        clipboardManager.setText(AnnotatedString(it))
                        toast(R.string.value_copied_to_clipboard)
                    },
                )
            }
        }
    }
}

internal val DonationPlatforms = emptyList<Donation.Platform>()

@Suppress("SpellCheckingInspection")
internal val CryptoAddresses = emptyList<Donation.Crypto>()
