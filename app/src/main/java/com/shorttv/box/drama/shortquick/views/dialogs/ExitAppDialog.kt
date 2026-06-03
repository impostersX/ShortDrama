package com.shorttv.box.drama.shortquick.views.dialogs

import android.content.Context
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.DialogExitAppBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseDialog
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha

class ExitAppDialog(context: Context, val onClickExit: () -> Unit) :
    BaseDialog<DialogExitAppBinding>(context) {

    override fun getLayoutDialog(): Int {
        return R.layout.dialog_exit_app
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.tvExit.onClickAlpha {
            dismiss()
            onClickExit()
        }
        mBinding.tvContinue.onClickAlpha {
            dismiss()
        }
    }
}