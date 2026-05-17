package com.kiddev.alarmme.ui.screen.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.data.dummy.OnboardingData
import com.kiddev.alarmme.data.model.OnBoardingModel

@Composable
fun OnBoardingGraphUi(
    onBoardingModel: OnBoardingModel
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Image(
            painter = painterResource(id = onBoardingModel.image),
            contentDescription = stringResource(onBoardingModel.title),
            modifier = Modifier.fillMaxWidth(),
            alignment = Alignment.Center,
        )

        Text(
            text = stringResource(onBoardingModel.title),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.size(16.dp))

        Text(
            text = stringResource(onBoardingModel.description),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.size(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun OnBoardingGraphUiPreview1() {
    OnBoardingGraphUi(onBoardingModel = OnboardingData.items[0])
}

@Preview(showBackground = true)
@Composable
fun OnBoardingGraphUiPreview2() {
    OnBoardingGraphUi(onBoardingModel = OnboardingData.items[1])
}

@Preview(showBackground = true)
@Composable
fun OnBoardingGraphUiPreview3() {
    OnBoardingGraphUi(onBoardingModel = OnboardingData.items[2])
}

@Preview(showBackground = true)
@Composable
fun OnBoardingGraphUiPreview4() {
    OnBoardingGraphUi(onBoardingModel = OnboardingData.items[3])
}
