package com.music.spotui.ui.components

import android.content.Context
import android.os.PowerManager
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import app.myspoti.power.BatteryExemption

@Composable
fun BatteryBackgroundPrompt() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("revera_announcements", Context.MODE_PRIVATE) }
    val powerSave = remember {
        runCatching { context.getSystemService(PowerManager::class.java)?.isPowerSaveMode == true }.getOrDefault(false)
    }
    var visible by remember {
        mutableStateOf(!BatteryExemption.isExempt(context) && !prefs.getBoolean("battery_prompt_dismissed_v1", false))
    }
    if (!visible) return
    val dismiss = {
        prefs.edit().putBoolean("battery_prompt_dismissed_v1", true).apply()
        visible = false
    }
    val body = if (powerSave) {
        "Power Saving Mode and battery optimization are active. Allow unrestricted background battery so playback does not go silent or stop when using other apps or Android Auto."
    } else {
        "Allow unrestricted background battery so playback does not go silent or stop when switching apps, using Power Saving Mode, or driving with Android Auto."
    }
    AlertDialog(
        onDismissRequest = dismiss,
        title = { Text("Keep music playing in background") },
        text = { Text(body) },
        confirmButton = {
            TextButton(onClick = { BatteryExemption.request(context); visible = false }) { Text("Allow") }
        },
        dismissButton = { TextButton(onClick = dismiss) { Text("Not now") } },
    )
}
