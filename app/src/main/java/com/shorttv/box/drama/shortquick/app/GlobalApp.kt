package com.shorttv.box.drama.shortquick.app

import android.annotation.SuppressLint
import android.app.ActivityManager
import android.app.Application
import android.os.Build
import android.os.StrictMode
import android.webkit.WebView
import com.shorttv.box.drama.shortquick.BuildConfig
import com.shorttv.box.drama.shortquick.notification.ServiceNotificationManager
import com.shorttv.box.drama.shortquick.utils.SharePrefUtils
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class GlobalApp : Application() {
    companion object {
        @SuppressLint("StaticFieldLeak")
        lateinit var instance: GlobalApp

        var isShowDialogFullIntent = false
        var isShowDialogNotification = false

        var isShowRecommendDialog = false

        var mapLockMovie: MutableMap<String, Boolean> = mutableMapOf()

    }

    init {
        instance = this
    }

    @Inject
    lateinit var serviceNotificationManager: ServiceNotificationManager

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            StrictMode.setThreadPolicy(
                StrictMode.ThreadPolicy.Builder()
                    .detectDiskReads()
                    .detectDiskWrites()
                    .detectNetwork()   // or .detectAll() for all detectable problems
                    .detectAll()
                    .penaltyLog()
                    .build()
            )
            StrictMode.setVmPolicy(
                StrictMode.VmPolicy.Builder()
                    .detectLeakedSqlLiteObjects()
                    .detectLeakedClosableObjects()
                    .penaltyLog()
                    //.penaltyDeath() // crash app.
                    .build()
            )
        }

        SharePrefUtils.init(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val processName = getProcessName()
            if (processName !== packageName) {
                WebView.setDataDirectorySuffix(processName)
            }
        }
    }

    fun isAppInForeground(): Boolean {
        val am = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        val appProcesses = am.runningAppProcesses ?: return false

        for (process in appProcesses) {
            if (process.processName == packageName) {
                return process.importance ==
                        ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND
            }
        }
        return false
    }
}