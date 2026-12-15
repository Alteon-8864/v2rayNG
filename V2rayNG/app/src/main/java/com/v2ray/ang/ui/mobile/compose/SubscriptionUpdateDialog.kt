package com.v2ray.ang.ui.mobile.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.v2ray.ang.AppConfig
import com.v2ray.ang.R
import com.v2ray.ang.handler.MmkvManager.rememberMmkvBool
import com.v2ray.ang.vm.SubscriptionUpdateViewModel

@Composable
private fun CompactSettingsSwitchItem(
    title: String,
    summary: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val alpha = if (enabled) 1f else 0.38f
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(if (enabled) Modifier.clickable { onCheckedChange(!checked) } else Modifier)
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = alpha),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!summary.isNullOrEmpty()) {
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = alpha),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = checked,
            onCheckedChange = if (enabled) onCheckedChange else null,
            enabled = enabled,
            modifier = Modifier.scale(0.75f),
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.onSecondary,
                checkedTrackColor = MaterialTheme.colorScheme.secondary
            )
        )
    }
}

/**
 * Update options for the current subscription only. There is no
 * subscription picker: confirming updates [currentSubId] alone, and the
 * confirm button stays disabled when there is no current subscription.
 */
@Composable
fun SubscriptionUpdateDialog(
    currentSubId: String?,
    updateViewModel: SubscriptionUpdateViewModel = viewModel(),
    onLoadingStateChanged: ((Boolean) -> Unit)? = null,
    onUpdated: () -> Unit = {},
    onDismiss: () -> Unit
) {
    var updateSubscription by rememberMmkvBool(AppConfig.PREF_UPDATE_SUBSCRIPTION, false)
    var autoTestAfterUpdateSubscription by rememberMmkvBool(AppConfig.PREF_AUTO_TEST_AFTER_UPDATE_SUBSCRIPTION, false)
    var autoRemoveInvalidAfterTest by rememberMmkvBool(AppConfig.PREF_AUTO_REMOVE_INVALID_AFTER_TEST, false)
    var autoSortAfterTest by rememberMmkvBool(AppConfig.PREF_AUTO_SORT_AFTER_TEST, false)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.title_sub_update_more),
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            Column {
                CompactSettingsSwitchItem(
                    title = stringResource(R.string.title_sub_update),
                    checked = updateSubscription,
                    onCheckedChange = { updateSubscription = it }
                )
                CompactSettingsSwitchItem(
                    title = stringResource(R.string.title_pref_auto_test_after_update_subscription),
                    summary = stringResource(R.string.summary_pref_auto_test_after_update_subscription),
                    checked = autoTestAfterUpdateSubscription,
                    onCheckedChange = { autoTestAfterUpdateSubscription = it }
                )
                CompactSettingsSwitchItem(
                    title = stringResource(R.string.title_pref_auto_remove_invalid_after_test),
                    summary = stringResource(R.string.summary_pref_auto_remove_invalid_after_test),
                    checked = autoRemoveInvalidAfterTest,
                    onCheckedChange = { autoRemoveInvalidAfterTest = it }
                )
                CompactSettingsSwitchItem(
                    title = stringResource(R.string.title_pref_auto_sort_after_test),
                    summary = stringResource(R.string.summary_pref_auto_sort_after_test),
                    checked = autoSortAfterTest,
                    onCheckedChange = { autoSortAfterTest = it }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onDismiss()
                    currentSubId?.let { subId ->
                        updateViewModel.updateSubscriptionsMore(
                            subIds = listOf(subId),
                            onUpdated = onUpdated
                        )
                    }
                },
                enabled = currentSubId != null
            ) {
                Text(text = stringResource(R.string.action_ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.action_cancel))
            }
        }
    )
}
