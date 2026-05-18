package com.kiddev.alarmme.ui.home.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.component.AppCard
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun FooterComponent(
    text: Int = R.string.once_activated_any_touch_or_movement_will_trigger_the_alarm_use_your_pin_to_deactivate,
) {
    AppCard(
        modifier = Modifier.fillMaxWidth()
    ){
        Text(text = stringResource(text),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Preview
@Composable
fun FooterComponentPreview() {
    AlarmMeTheme {
        FooterComponent(R.string.protection_is_currently_active_any_touch_or_movem)
    }
}