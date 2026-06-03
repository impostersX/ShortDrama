package com.shorttv.box.drama.shortquick.views.dialogs

import android.content.Context
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.DialogVideoLoadingBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseDialog


class VideoLoadingDialog(context: Context) :
    BaseDialog<DialogVideoLoadingBinding>(context) {

    override fun getLayoutDialog(): Int {
        return R.layout.dialog_video_loading
    }

    override fun initViews() {
        super.initViews()
        setCancelable(false)
        setCanceledOnTouchOutside(false)
    }
}