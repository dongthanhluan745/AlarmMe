package com.kiddev.alarmme.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kiddev.alarmme.ui.dialog.ActivateDialogContent
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun HomeScreen(
    onSettingClick: () -> Unit = {},
    onPremiumClick: () -> Unit = {}
) {
    var showActivateDialog by remember { mutableStateOf(false) }
    var isProtectionActive by remember { mutableStateOf(false) }
    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            HomeHeader(
                onSettingClick = onSettingClick
            )
        }
    ) { paddingValues ->
        HomeContent(
            modifier = Modifier.padding(paddingValues),
            onPremiumClick = onPremiumClick,
            isProtectionActive = isProtectionActive,
            onProtectionClick = {
                if (!isProtectionActive) {
                    showActivateDialog = true
                } else {
                    isProtectionActive = false
                    /*Todo deactivate protection*/
                }
            },
        )
    }

    if (showActivateDialog) {
        ActivateDialogContent(
            onDismiss = {
                showActivateDialog = false
                // không đổi isProtectionActive
            },
            onConfirm = {
                showActivateDialog = false
                isProtectionActive = true   // fake ON sau khi Confirm + đóng dialog
            },
        )
    }

}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    AlarmMeTheme {
        HomeScreen()

    }
}