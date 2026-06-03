package com.shorttv.box.drama.shortquick.utils

import android.content.Context
import android.content.Intent
import com.shorttv.box.drama.shortquick.BuildConfig
import com.shorttv.box.drama.shortquick.R

object ShareUtils {
    fun shareApp(context: Context) {
        try {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(
                Intent.EXTRA_SUBJECT,
                context.resources.getString(R.string.app_name)
            )
            var shareMessage = "Maybe you will like\nDownload now:"
            shareMessage =
                "${shareMessage}https://play.google.com/store/apps/details?id=${BuildConfig.APPLICATION_ID}".trimIndent()
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
            shareIntent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(Intent.createChooser(shareIntent, "Choose one"))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}