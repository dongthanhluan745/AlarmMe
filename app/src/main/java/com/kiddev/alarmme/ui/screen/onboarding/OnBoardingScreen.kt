package com.kiddev.alarmme.ui.screen.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kiddev.alarmme.R
import com.kiddev.alarmme.data.datastore.AppPreferences
import com.kiddev.alarmme.data.dummy.OnboardingData
import com.kiddev.alarmme.ui.theme.AlarmMeTheme
import kotlinx.coroutines.launch

@Composable
fun OnBoardingScreen(
    onFinish: () -> Unit,
    viewModel: OnBoardingViewModel = viewModel(
        factory = OnBoardingViewModelFactory(
            AppPreferences(LocalContext.current.applicationContext),
        ),
    ),
) {
    val showSkip by viewModel.showSkip.collectAsStateWithLifecycle()

    val pagerState = rememberPagerState(initialPage = 0) {
        OnboardingData.items.size
    }

    val buttonState = remember {
        derivedStateOf {
            when (pagerState.currentPage) {
                0 -> listOf(R.string.onboarding_empty, R.string.onboarding_next)
                1 -> listOf(R.string.onboarding_back, R.string.onboarding_next)
                2 -> listOf(R.string.onboarding_back, R.string.onboarding_next)
                3 -> listOf(R.string.onboarding_back, R.string.onboarding_start)
                else -> listOf(R.string.onboarding_empty, R.string.onboarding_empty)
            }
        }
    }

    val scope = rememberCoroutineScope()

    fun finishOnboarding() {
        viewModel.onOnboardingCompleted()
        onFinish()
    }

    Scaffold(
        topBar = {
            if (showSkip) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    contentAlignment = Alignment.CenterEnd,
                ) {
                    TextButton(onClick = ::finishOnboarding) {
                        Text(text = stringResource(R.string.onboarding_skip),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    ButtonUI(
                        text = buttonState.value[0],
                        backgroundColor = Color.Transparent,
                    ) {
                        scope.launch {
                            if (pagerState.currentPage > 0) {
                                pagerState.animateScrollToPage(pagerState.currentPage - 1)
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center,
                ) {
                    IndicatorUI(
                        pageSize = OnboardingData.items.size,
                        currentPage = pagerState.currentPage,
                    )
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterEnd,
                ) {
                    ButtonUI(text = buttonState.value[1]) {
                        scope.launch {
                            if (pagerState.currentPage < OnboardingData.items.size - 1) {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            } else {
                                finishOnboarding()
                            }
                        }
                    }
                }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
        ) {
            HorizontalPager(state = pagerState) { index ->
                OnBoardingGraphUi(OnboardingData.items[index])
            }
        }
    }
}

@Preview
@Composable
fun OnBoardingScreenPreview() {
    AlarmMeTheme {
        OnBoardingScreen(onFinish = {})
    }
}
