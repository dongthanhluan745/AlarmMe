package com.kiddev.alarmme.ui.home.component

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
fun ButtonComponent(
    brush: Brush = AppBrush.RedGradient,
    @DrawableRes icon: Int = R.drawable.ic_lock,
    @StringRes text: Int = R.string.activate_protection,
    onClick: () -> Unit = {}

){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(brush = brush)
            .clickable(
                onClick = onClick
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            painterResource(id = icon),
            contentDescription = stringResource(R.string.lock)
            , tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(16.dp)
        )
        Text(text = stringResource(text),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(16.dp)

        )
    }

}

@Preview()
@Composable
fun ActiveButtonPreview(){
    AlarmMeTheme {
        ButtonComponent {

        }
    }
}

@Preview()
@Composable
fun InactiveButtonPreview(
    brush: Brush = AppBrush.OrangeGradient,
    icon: Int = R.drawable.ic_active,
    text: Int = R.string.stop_protection,
    onClick: () -> Unit = {}
){
    AlarmMeTheme {
        ButtonComponent (brush = brush, icon = icon, text = text, onClick = onClick)
    }
}