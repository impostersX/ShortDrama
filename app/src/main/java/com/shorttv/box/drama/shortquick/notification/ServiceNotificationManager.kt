package com.shorttv.box.drama.shortquick.notification

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Context.NOTIFICATION_SERVICE
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.core.app.NotificationCompat
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.views.activities.splash.SplashActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import jakarta.inject.Singleton


@Singleton
class ServiceNotificationManager @Inject constructor(
    @ApplicationContext val context: Context,
) {

    companion object {
        const val CHANNEL_ID = "daily_notification_channel"
        private const val CHANNEL_ID_LOCK = "daily_notification_channel_lock"
        const val REQUEST_CODE_APP_MAPS = 112
        const val ID_NOTIFICATION_NORMAL = 1112
        const val ID_NOTIFICATION_LOCK = 1111
    }

    fun cancelAllNotification() {
        val notificationManager: NotificationManager =
            context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancelAll()
    }

    fun createNotificationNormalOffline(notificationData: NotificationData) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager: NotificationManager =
                context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            val isChannel = notificationManager.getNotificationChannel(CHANNEL_ID)
            if (isChannel == null) {
                val nameJobHide = "Daily Notifications"
                val importanceJobHide = NotificationManager.IMPORTANCE_DEFAULT
                val channelJobHide = NotificationChannel(CHANNEL_ID, nameJobHide, importanceJobHide)
                notificationManager.createNotificationChannel(channelJobHide)
            }
        }
        val notificationManager =
            context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(ID_NOTIFICATION_NORMAL)
        val bitmap: Bitmap = BitmapFactory.decodeResource(context.resources, notificationData.res)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setLargeIcon(bitmap)
            .setStyle(
                NotificationCompat.BigPictureStyle()
                    .bigPicture(bitmap)
                    .setBigContentTitle(notificationData.title)
                    .setSummaryText(notificationData.message)
                    .bigLargeIcon(null as Bitmap?)
            )
            .setContentTitle(notificationData.title)
            .setContentText(notificationData.message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(getResultPendingIntent())
            .setAutoCancel(true)
            .setShowWhen(false)
            .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
            .build()
        val notificationId = ID_NOTIFICATION_NORMAL
        Log.e("TAG", "createNotificationNormalOffline: ")
        notificationManager.notify(notificationId, notification)
    }

    fun createNotificationLock(notificationData: NotificationData) {
        val notificationManager =
            context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val channelId = CHANNEL_ID_LOCK

        notificationManager.cancel(ID_NOTIFICATION_LOCK)
        val nameJobHide = "Daily Notifications Lock"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                nameJobHide,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(notificationData.title)
            .setContentText(notificationData.message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(getResultPendingIntent())
            .setAutoCancel(true)
            .build()
        notificationManager.notify(ID_NOTIFICATION_LOCK, notification)
    }

    private fun getResultPendingIntent(): PendingIntent {
        val resultIntent = Intent(context, SplashActivity::class.java)
        resultIntent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
        resultIntent.putExtra(AppConstants.OPEN_FROM_NOTIFICATION, true)
        val resultPendingIntent = PendingIntent.getActivity(
            context, REQUEST_CODE_APP_MAPS, resultIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        return resultPendingIntent
    }
}
