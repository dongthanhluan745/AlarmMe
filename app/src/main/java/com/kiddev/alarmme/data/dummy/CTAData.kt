package com.kiddev.alarmme.data.dummy

import com.kiddev.alarmme.R
import com.kiddev.alarmme.data.model.CTAModel

object CTAData {

    val Secure = CTAModel(
        iconRes = R.drawable.ic_shield_red,
        title = R.string.secure
    )
    val Alarm = CTAModel(
        iconRes = R.drawable.ic_ring,
        title = R.string.alarm
    )
    val Pin = CTAModel(
        iconRes = R.drawable.ic_lock,
        title = R.string.pin
    )

    val items = listOf(
        Secure,
        Alarm,
        Pin
    )
}