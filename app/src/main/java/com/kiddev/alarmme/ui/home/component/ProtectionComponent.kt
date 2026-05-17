package com.kiddev.alarmme.ui.home.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.component.AppCard
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun ProtectionComponent(
    titleColor : Color = MaterialTheme.colorScheme.onPrimary,
    commonColor : Color = MaterialTheme.colorScheme.outline,
    @DrawableRes iconInside: Int = R.drawable.ic_phone,

    ) {

    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        backgroundColor = MaterialTheme.colorScheme.surface,
        borderColor = commonColor
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AppCard(
                modifier = Modifier.size(72.dp),
                shape = CircleShape,
                borderColor = null,
                backgroundColor = commonColor
            ) {

                Image(
                    painter = painterResource(id = iconInside),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(14.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.protection_inactive),
                style = MaterialTheme.typography.titleMedium,
                color = titleColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                textAlign = TextAlign.Center,
                text = stringResource(R.string.tap_the_button_below_to_activate_alarm),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun InactiveProtection(){
    AlarmMeTheme {
        ProtectionComponent()
    }
}

@Preview(showBackground = true)
@Composable
fun ActiveProtection(){
    AlarmMeTheme {
        ProtectionComponent(
            titleColor = MaterialTheme.colorScheme.secondary,
            commonColor = MaterialTheme.colorScheme.secondary,
            iconInside = R.drawable.ic_shield
        )
    }
}