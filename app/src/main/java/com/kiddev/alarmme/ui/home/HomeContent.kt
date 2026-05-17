package com.kiddev.alarmme.ui.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.component.AppButton
import com.kiddev.alarmme.ui.component.AppCard
import com.kiddev.alarmme.ui.home.component.ProtectionComponent
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun HomeContent(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp, 16.dp, 16.dp)
            .clip(RoundedCornerShape(0.dp, 0.dp, 16.dp, 16.dp))
            .background(color = MaterialTheme.colorScheme.primaryContainer)
            .verticalScroll(rememberScrollState())

    ) {
        Spacer(modifier = Modifier.height(24.dp))

        ProtectionComponent()

        Spacer(modifier = Modifier.height(24.dp))


        ButtonComponent()
//
//        HistoryStatisticComponent()
//
//        PremiumComponent()
//
//        CTAComponent()
//
//        FooterComponent()

    }
}


@Composable
fun ButtonComponent(){
    AppButton(text = "test",
        onClick = {},
        shadowElevation = 16.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
        )

}

/* Preview*/

@Preview(showBackground = true)
@Composable
fun HomeContentPreview(){
    AlarmMeTheme {
        HomeContent()
    }
}
