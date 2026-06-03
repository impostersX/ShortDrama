package com.shorttv.box.drama.shortquick.views.dialogs

import android.content.Context
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.DialogFeedbackBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.views.bases.BaseDialog
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha
import com.shorttv.box.drama.shortquick.views.bases.ext.showToastByString

class FeedbackDialog(context: Context) : BaseDialog<DialogFeedbackBinding>(context) {

    override fun getLayoutDialog(): Int {
        return R.layout.dialog_feedback
    }

    override fun initViews() {
        super.initViews()
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.ivClose.onClickAlpha {
            dismiss()
        }
        mBinding.btnFeedback.onClickAlpha {
            val feedback = mBinding.edtFeedback.text.trim()
            if (feedback == "") {
                context.showToastByString("Please enter your feedback!")
            } else {
                dismiss()
                AppUtils.sendEmailMore(
                    context,
                    arrayOf(AppConstants.EMAIL_FEEDBACK),
                    "",
                    feedback.toString()
                )
            }
        }
    }
}