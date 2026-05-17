package com.kiddev.alarmme.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun HomeScreen(onSettingClick: () -> Unit = {},
               onPremiumClick: () -> Unit ={}
) {
    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            HomeHeader(onSettingClick = onSettingClick)
        }
    ) { paddingValues ->
        HomeContent(
            modifier = Modifier.padding(paddingValues),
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