package org.daystack.commons.compose.settings

import androidx.compose.material3.DividerDefaults
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import org.daystack.commons.compose.theme.SimpleTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import org.daystack.commons.compose.extensions.MyDevices
import org.daystack.commons.compose.theme.AppThemeSurface
import org.daystack.commons.compose.theme.divider_grey

@Composable
fun SettingsHorizontalDivider(
    modifier: Modifier = Modifier,
    color: Color = divider_grey,
    thickness: Dp = DividerDefaults.Thickness,
) {
    // daystack: groups are rounded cards, so the full-width rule between groups is gone
    Spacer(modifier = modifier.height(SimpleTheme.dimens.padding.small))
}


@Composable
@MyDevices
private fun SettingsHorizontalDividerPreview() {
    AppThemeSurface {
        SettingsHorizontalDivider()
    }
}
