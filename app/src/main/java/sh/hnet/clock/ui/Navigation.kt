package sh.hnet.clock.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import sh.hnet.clock.R

/** Navigation bar destinations, in the bar's order. The app's icons are filled (the owner, 1 Dec 2026; decisions-m3 item 8), an unselected destination keeps the outlined one as M3's bar draws it. */
enum class Tab(@param:StringRes val label: Int, @param:DrawableRes val icon: Int, @param:DrawableRes val selectedIcon: Int) {
    ALARMS(R.string.label_nav_alarms, R.drawable.ic_alarm_outlined, R.drawable.ic_alarm),
    CLOCK(R.string.label_nav_clock, R.drawable.ic_schedule_outlined, R.drawable.ic_schedule),
    TIMER(R.string.label_nav_timer, R.drawable.ic_hourglass_outlined, R.drawable.ic_hourglass),
    STOPWATCH(R.string.label_nav_stopwatch, R.drawable.ic_timer_outlined, R.drawable.ic_timer),
}

/** Pages of the one back stack: the destinations (with the navigation bar) and what opens over them. */
@Serializable
sealed interface Screen : NavKey {
    @Serializable data object Home : Screen
    /** The city search; with [home] it chooses the home time zone instead of adding a city. */
    @Serializable data class AddCity(val home: Boolean = false) : Screen
    @Serializable data class Alarm(val id: Long) : Screen
    @Serializable data class AlarmSound(val id: Long) : Screen
    @Serializable data object Settings : Screen
    @Serializable data object SettingsAlarms : Screen
    @Serializable data object SettingsNewAlarmSound : Screen
    @Serializable data object SettingsReliability : Screen
    @Serializable data object SettingsClock : Screen
    @Serializable data object SettingsTimers : Screen
    @Serializable data object SettingsTimerSound : Screen
    @Serializable data object TimerPresets : Screen
    @Serializable data object SettingsLanguage : Screen
    @Serializable data object SettingsBackup : Screen
    @Serializable data object SettingsReset : Screen
    @Serializable data object SettingsAbout : Screen
    @Serializable data object SettingsWhatsNew : Screen
    @Serializable data object SettingsLicense : Screen
    @Serializable data object SettingsLicenses : Screen
}
