package com.kiddev.alarmme.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

@Composable
fun AppButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,

    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    brush: Brush? = null,

    contentColor: Color = MaterialTheme.colorScheme.onPrimary,

    borderColor: Color? = null,
    borderWidth: Dp = 1.dp,

    shape: Shape = RoundedCornerShape(16.dp),

    shadowElevation: Dp = 0.dp,
    blurRadius: Dp = 0.dp
) {

    Box(
        modifier = modifier
            .shadow(
                elevation = shadowElevation,
                shape = shape
            )
            .clip(shape)
            .then(
                if (brush != null) {
                    Modifier.background(brush)
                } else {
                    Modifier.background(backgroundColor)
                }
            )
            .then(
                if (borderColor != null) {
                    Modifier.border(
                        borderWidth,
                        borderColor,
                        shape
                    )
                } else {
                    Modifier
                }
            )
            .blur(blurRadius)
            .clickable(
                onClick = onClick
            )
            .padding(
                horizontal = 20.dp,
                vertical = 10.dp
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview
@Composable
fun ButtonPreview(){
    AlarmMeTheme {
        AppButton(text = "Test",
            onClick = {})
    }
}