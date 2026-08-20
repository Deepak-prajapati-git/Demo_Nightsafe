package com.example.demo_nightsafe.util

import android.telephony.SmsManager

object SmsSender {
    fun sendEmergencySms(phoneNumber: String, name: String, locationLink: String) {
        try {
            val smsManager = SmsManager.getDefault()
            val message = "NightSafe Alert: $name may need help. Live location: $locationLink"
            smsManager.sendTextMessage(phoneNumber, null, message, null, null)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
