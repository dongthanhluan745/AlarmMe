package com.kiddev.alarmme.ui.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun IndicatorUI (
    pageSize: Int,
    currentPage: Int,
    selectedColor: Color = MaterialTheme.colorScheme.primary,
    unSelectedColor: Color = Color.LightGray,
){
    Row(horizontalArrangement = Arrangement.SpaceBetween) {
        repeat(pageSize){
            Spacer(modifier = Modifier.size(8.dp))
            Box(modifier = Modifier
                .height(8.dp)
                .width(if(it == currentPage) 32.dp else 8.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(color = if(it == currentPage) selectedColor else unSelectedColor)

            ){

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IndicatorUIPreview(){
    IndicatorUI(4,1)

}