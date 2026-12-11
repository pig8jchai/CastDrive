package com.example.i18n

import android.app.Activity
import android.app.Application
import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.Locale
import androidx.annotation.StringRes

object AppLanguage {
    private const val PREFS = "ui_language"

    fun localized(context: Context): Context {
        if (Build.VERSION.SDK_INT >= 33) return context
        val tag = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("tag", "") ?: ""
        if (tag.isEmpty()) return context
        val config = Configuration(context.resources.configuration)
        config.setLocale(Locale.forLanguageTag(tag))
        return context.createConfigurationContext(config)
    }

    fun select(activity: Activity, tag: String) {
        if (Build.VERSION.SDK_INT >= 33) {
            activity.getSystemService(LocaleManager::class.java).applicationLocales = LocaleList.forLanguageTags(tag)
        } else {
            activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString("tag", tag).apply()
            CnStrings.refresh()
            activity.recreate()
        }
    }
}

class CastDriveApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        CnStrings.application = this
        CnStrings.refresh()
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        CnStrings.refresh()
    }
}

object CnStrings {
    internal lateinit var application: Application
    private lateinit var context: Context
    internal fun refresh() { context = AppLanguage.localized(application) }
    fun get(@StringRes id: Int, vararg args: Any?): String =
        if (args.isEmpty()) context.getString(id) else context.getString(id, *args)
}
