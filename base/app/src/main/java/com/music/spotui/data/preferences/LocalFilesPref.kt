package com.music.spotui.data.preferences

import android.content.Context

/** Local Files entry is permanently hidden in Revera Test builds. */
object LocalFilesPref {
    val shown: Boolean = false

    fun init(context: Context) {}

    fun set(context: Context, value: Boolean) {}
}
