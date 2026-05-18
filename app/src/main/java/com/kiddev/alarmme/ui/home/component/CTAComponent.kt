package com.kiddev.alarmme.ui.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.data.dummy.CTAData
import com.kiddev.alarmme.data.model.CTAModel
import com.kiddev.alarmme.ui.component.AppCard


@Composable
fun CTAComponent() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        CTAItem(
            model = CTAData.Secure,
            modifier = Modifier.weight(1f)
        )

        CTAItem(
            model = CTAData.Alarm,
            modifier = Modifier.weight(1f)
        )

        CTAItem(
            model = CTAData.Pin,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun CTAItem(
    model: CTAModel,
    modifier: Modifier = Modifier
) {

    AppCard(
        modifier = modifier
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                painter = painterResource(id = model.iconRes),
                contentDescription = stringResource(model.title),
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = stringResource(model.title),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}