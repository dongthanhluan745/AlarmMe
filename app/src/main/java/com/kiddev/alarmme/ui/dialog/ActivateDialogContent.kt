package com.kiddev.alarmme.ui.dialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.component.AppCard
import com.kiddev.alarmme.ui.home.component.ButtonComponent
import com.kiddev.alarmme.ui.theme.AlarmMeTheme
import com.kiddev.alarmme.ui.theme.AlarmPalette
import com.kiddev.alarmme.ui.theme.AppBrush

@Composable
fun ActivateDialogContent(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    AppDialog(onDismiss = onDismiss) {
        Column {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(AppBrush.RedGradient)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.ic_active_dialog),
                    contentDescription = null,
                    modifier = Modifier.size(112.dp)
                )

                Text(
                    stringResource(R.string.dialog_active_title),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleLarge

                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.your_phone_will_be_monitored_for_any_unauthorized),
                    color = AlarmPalette.textBodyColor,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
            val shape = RoundedCornerShape(
                bottomStart = 16.dp,
                bottomEnd = 16.dp
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, AlarmPalette.Primary, shape)
                    .clip(shape)
                    .background(AlarmPalette.backgroundCard)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),

            ) {
                AppCard(
                    backgroundColor = AlarmPalette.orange30,
                    borderColor = AlarmPalette.orange50
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.ic_warning),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)

                            )

                            Text(
                                stringResource(R.string.important),
                                color = AlarmPalette.yellow,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Spacer(Modifier.height(5.dp))
                        Text(
                            stringResource(R.string.alarm_will_trigger_on_any_touch),
                            color = AlarmPalette.yellow,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            stringResource(R.string.enter_pin_to_deactivate),
                            color = AlarmPalette.yellow,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            stringResource(R.string.keep_your_phone_stable),
                            color = AlarmPalette.yellow,
                            style = MaterialTheme.typography.bodyLarge
                        )


                    }
                }

                ButtonComponent(
                    text = R.string.yes_active_now,
                    onClick = onConfirm,
                    brush = AppBrush.GreenGradient,
                    icon = R.drawable.ic_confirm)

                ButtonComponent(
                    text = R.string.cancel,
                    onClick = onDismiss,
                    brush = AppBrush.OrangeGradient,
                    icon = R.drawable.ic_cancel)
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
private fun ActivateDialogContentPreview() {
    AlarmMeTheme {
        ActivateDialogContent(onDismiss = {}, onConfirm = {})
    }
}