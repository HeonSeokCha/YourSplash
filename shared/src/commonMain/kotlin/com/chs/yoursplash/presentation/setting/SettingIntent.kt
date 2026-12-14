package com.chs.yoursplash.presentation.setting

sealed interface SettingIntent {
    data object ClickLoad : SettingIntent
    data object ClickDownload : SettingIntent
    data object ClickWallpaper : SettingIntent
    data object ClickViewType : SettingIntent
    data object ClickSave : SettingIntent
    data class SelectValue(val value: Enum<*>) : SettingIntent
    data object CloseDialog : SettingIntent
}