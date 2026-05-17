package com.kiddev.alarmme.ui.home

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.theme.AlarmMeTheme
import com.kiddev.alarmme.ui.theme.AppBrush

@Composable
fun HomeHeader(
    backgroundColor: Brush = AppBrush.RedGradient,
    @StringRes bodyContent: Int = R.string.keep_your_phone_secure,
    @DrawableRes icon: Int = R.drawable.ic_alarm,
    onActionClick: () -> Unit = {},
    onSettingClick: () -> Unit = {}

){
    Box(modifier = Modifier
        .fillMaxWidth()
        .padding(top = 16.dp, start = 16.dp, end = 16.dp)
        .clip(RoundedCornerShape(16.dp, 16.dp, 0.dp, 0.dp))
        .background(backgroundColor)

    ){
        Image(painterResource(id = icon),
            contentDescription = "Alarm",
            modifier = Modifier.align(Alignment.CenterEnd)
        )

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.don_t_touch_my_phone),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary,

            )

            Row {
                IconButton(
                    onClick = onActionClick
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_action),
                        contentDescription = stringResource(R.string.action),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }

                IconButton(
                    onClick = onSettingClick
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_setting),
                        contentDescription = stringResource(R.string.setting),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        Text(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .align(Alignment.BottomStart),
            text = stringResource(bodyContent),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimary,

            )
    }
}


@Preview(showBackground = true)
@Composable
fun HomeHeaderOffPreview(){
    AlarmMeTheme {
        HomeHeader()
    }
}

@Preview(showBackground = true)
@Composable
fun HomeHeaderOnPreview(){
    AlarmMeTheme {
        HomeHeader(
            backgroundColor = AppBrush.GreenGradient,
            bodyContent = R.string.your_phone_is_protected,
            icon = R.drawable.ic_alarm_on
        )
    }
}