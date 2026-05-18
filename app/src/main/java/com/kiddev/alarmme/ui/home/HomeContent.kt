package com.kiddev.alarmme.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.ui.home.component.ButtonComponent
import com.kiddev.alarmme.ui.home.component.CTAComponent
import com.kiddev.alarmme.ui.home.component.FooterComponent
import com.kiddev.alarmme.ui.home.component.HistoryStatisticComponent
import com.kiddev.alarmme.ui.home.component.PremiumComponent
import com.kiddev.alarmme.ui.home.component.ProtectionComponent
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun HomeContent(modifier: Modifier = Modifier,
                onPremiumClick: () -> Unit = {}) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(
                bottomStart = 16.dp,
                bottomEnd = 16.dp
            ))
            .background(color = MaterialTheme.colorScheme.primaryContainer)
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)

    ) {
        ProtectionComponent()

        ButtonComponent()

        HistoryStatisticComponent()

        PremiumComponent(
            onClick = onPremiumClick
        )

        CTAComponent()

        FooterComponent()

    }
}

/* Preview*/

@Preview(showBackground = true)
@Composable
fun HomeContentPreview() {
    AlarmMeTheme {
        HomeContent()
    }
}
