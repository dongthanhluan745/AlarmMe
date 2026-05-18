package com.kiddev.alarmme.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.ui.theme.AlarmMeTheme
import com.kiddev.alarmme.ui.theme.AlarmPalette

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    backgroundColor: Color = AlarmPalette.backgroundCard,
    borderColor: Color? = AlarmPalette.borderCard,
    content: @Composable BoxScope.() -> Unit = {}
) {

    Box(
        modifier = modifier
            .clip(shape)
            .background(backgroundColor)
            .then(
                if (borderColor != null) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = shape
                    )
                } else {
                    Modifier
                }
            ),
        content = content
    )
}

@Preview(showBackground = true)
@Composable
fun AppCardRectanglePreview() {
    AlarmMeTheme {
        AppCard(
            modifier = Modifier.size(120.dp)
        ) {

        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppCardOvalPreview() {
    AlarmMeTheme {
        AppCard(
            modifier = Modifier
                .width(180.dp)
                .height(80.dp),
            shape = RoundedCornerShape(50),
            backgroundColor = MaterialTheme.colorScheme.primary,
            borderColor = null
        ) {

        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppCardCirclePreview() {
    AlarmMeTheme {
        AppCard(
            modifier = Modifier.size(120.dp),
            shape = CircleShape,
            backgroundColor = MaterialTheme.colorScheme.secondary
        ) {

        }
    }
}