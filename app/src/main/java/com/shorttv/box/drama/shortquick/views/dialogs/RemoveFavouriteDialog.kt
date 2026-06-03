package com.shorttv.box.drama.shortquick.views.dialogs

import android.content.Context
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.DialogRemoveFavouriteBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseDialog
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha

class RemoveFavouriteDialog(context: Context, val onClickRemove: () -> Unit) :
    BaseDialog<DialogRemoveFavouriteBinding>(context) {

    override fun getLayoutDialog(): Int {
        return R.layout.dialog_remove_favourite
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.tvRemove.onClickAlpha {
            dismiss()
            onClickRemove()
        }
        mBinding.tvCancel.onClickAlpha {
            dismiss()
        }
    }
}