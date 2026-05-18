package com.kiddev.alarmme.ui.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.R
import com.kiddev.alarmme.ui.component.AppCard


@Composable
fun HistoryStatisticComponent() {
    Row() {
        AppCard(
            modifier = Modifier
                .weight(1f)
                .clickable(
                    onClick = {}
                )
        ) {
            Column(
                Modifier.padding(16.dp)

            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_history),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)

                )
                Spacer(Modifier.height(14.dp))

                Text(text = stringResource(R.string.history),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(text = stringResource(R.string.view_alert),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        AppCard(
            modifier = Modifier
                .weight(1f)
                .clickable(
                    onClick = {}
                ),
        ) {
            Column(
                Modifier.padding(16.dp)

            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_statistics),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)

                )

                Spacer(Modifier.height(14.dp))

                Text(text = stringResource(R.string.statistics),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(text = stringResource(R.string.view_stats),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

}