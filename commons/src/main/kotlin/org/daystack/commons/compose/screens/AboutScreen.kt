package org.daystack.commons.compose.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.daystack.commons.R
import org.daystack.commons.compose.extensions.MyDevices
import org.daystack.commons.compose.lists.SimpleColumnScaffold
import org.daystack.commons.compose.settings.SettingsGroup
import org.daystack.commons.compose.settings.SettingsHorizontalDivider
import org.daystack.commons.compose.settings.SettingsListItem
import org.daystack.commons.compose.settings.SettingsTitleTextComponent
import org.daystack.commons.compose.theme.AppThemeSurface
import org.daystack.commons.compose.theme.SimpleTheme

private val titleStartPadding = Modifier.padding(start = 40.dp)

@Composable
internal fun AboutScreen(
    goBack: () -> Unit,
    helpUsSection: @Composable () -> Unit,
    aboutSection: @Composable () -> Unit,
    socialSection: @Composable () -> Unit,
    otherSection: @Composable () -> Unit,
) {
    SimpleColumnScaffold(title = stringResource(id = R.string.about), goBack = goBack) {
        aboutSection()
        helpUsSection()
        socialSection()
        otherSection()
//        SettingsListItem(text = stringResource(id = R.string.about_footer))
    }
}

@Composable
internal fun HelpUsSection(
    onContributorsClick: () -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.help_us),
            modifier = titleStartPadding
        )
    }) {
        TwoLinerTextItem(
            click = onContributorsClick,
            text = stringResource(id = R.string.contributors),
            icon = R.drawable.ic_groups_outline_vector
        )

        SettingsHorizontalDivider()
    }
}

@Composable
internal fun OtherSection(
    onPrivacyPolicyClick: () -> Unit,
    onLicenseClick: () -> Unit,
    versionName: String,
    packageName: String,
    onVersionClick: () -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.other),
            modifier = titleStartPadding
        )
    }) {
        TwoLinerTextItem(
            click = onPrivacyPolicyClick,
            text = stringResource(id = R.string.privacy_policy),
            icon = R.drawable.ic_policy_outline_vector
        )
        TwoLinerTextItem(
            click = onLicenseClick,
            text = stringResource(id = R.string.third_party_licences),
            icon = R.drawable.ic_article_outline_vector
        )
        SettingsListItem(
            tint = SimpleTheme.colorScheme.onSurface,
            click = onVersionClick,
            text = versionName,
            description = packageName,
            icon = R.drawable.ic_info_outline_vector,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        SettingsHorizontalDivider()
    }
}


@Composable
internal fun AboutSection(
    setupFAQ: Boolean,
    setupKnownIssues: Boolean,
    onFAQClick: () -> Unit,
    onKnownIssuesClick: () -> Unit,
    onBasedOnClick: () -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.support),
            modifier = titleStartPadding
        )
    }) {
        if (setupFAQ) {
            TwoLinerTextItem(
                click = onFAQClick,
                text = stringResource(id = R.string.frequently_asked_questions),
                icon = R.drawable.ic_help_outline_vector
            )
        }

        if (setupKnownIssues) {
            TwoLinerTextItem(
                click = onKnownIssuesClick,
                text = stringResource(R.string.known_issues),
                icon = R.drawable.ic_bug_report_outline_vector
            )
        }

        TwoLinerTextItem(
            click = onBasedOnClick,
            text = stringResource(id = R.string.based_on_fossify),
            icon = R.drawable.ic_contact_support_outline_vector
        )
        SettingsHorizontalDivider()
    }
}

@Composable
internal fun SocialSection(
    onGithubClick: () -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.social),
            modifier = titleStartPadding
        )
    }) {
        SocialText(
            click = onGithubClick,
            text = stringResource(id = R.string.github),
            icon = R.drawable.ic_github_vector,
            tint = SimpleTheme.colorScheme.onSurface
        )
        SettingsHorizontalDivider()
    }
}

@Composable
internal fun SocialText(
    text: String,
    icon: Int,
    tint: Color? = null,
    click: () -> Unit,
) {
    SettingsListItem(
        click = click,
        text = text,
        icon = icon,
        isImage = true,
        tint = tint,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
internal fun TwoLinerTextItem(text: String, icon: Int, click: () -> Unit) {
    SettingsListItem(
        tint = SimpleTheme.colorScheme.onSurface,
        click = click,
        text = text,
        icon = icon,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@MyDevices
@Composable
private fun AboutScreenPreview() {
    AppThemeSurface {
        AboutScreen(
            goBack = {},
            helpUsSection = {
                HelpUsSection(
                    onContributorsClick = {}
                )
            },
            aboutSection = {
                AboutSection(
                    setupFAQ = true,
                    setupKnownIssues = true,
                    onFAQClick = {},
                    onKnownIssuesClick = {},
                    onBasedOnClick = {})
            },
            socialSection = {
                SocialSection(
                    onGithubClick = {}
                )
            }
        ) {
            OtherSection(
                onPrivacyPolicyClick = {},
                onLicenseClick = {},
                versionName = "5.0.4",
                packageName = "org.daystack.commons.samples",
                onVersionClick = {}
            )
        }
    }
}
