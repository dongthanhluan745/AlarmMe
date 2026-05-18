package com.kiddev.alarmme.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun HomeScreen(onSettingClick: () -> Unit = {},
               onPremiumClick: () -> Unit ={}
) {
    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            HomeHeader(
                onSettingClick = onSettingClick)
        }
    ) { paddingValues ->
        HomeContent(
            modifier = Modifier.padding(paddingValues),
            onPremiumClick = onPremiumClick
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