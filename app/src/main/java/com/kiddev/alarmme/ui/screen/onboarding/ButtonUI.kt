package com.kiddev.alarmme.ui.screen.onboarding

import androidx.annotation.StringRes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun ButtonUI(
    @StringRes text: Int = R.string.onboarding_next,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
        textStyle: TextStyle = MaterialTheme.typography.titleLarge,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    fontSize: Int = 14,
    onClick: () -> Unit,
){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor,
        ), shape = RoundedCornerShape(16.dp)

    ) {
        Text(text = stringResource(text), fontSize = fontSize.sp, style = textStyle)
    }
}

@Preview()
@Composable
fun NextButton(){
    AlarmMeTheme {
        ButtonUI() { }
    }
}

@Preview()
@Composable
fun Back(){
    ButtonUI(
        text = R.string.onboarding_back,
        backgroundColor = Color.Transparent,
        textColor = Color.Gray
    ) { }
}