package com.shorttv.box.drama.shortquick.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class OnboardModel(
    var image: Int = 0,
    var title: String = "",
    var content: String = ""
) : Parcelable