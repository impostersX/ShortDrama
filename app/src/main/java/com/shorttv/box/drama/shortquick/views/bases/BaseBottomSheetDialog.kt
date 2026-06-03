package com.shorttv.box.drama.shortquick.views.bases

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.utils.LanguageUtils

abstract class BaseBottomSheetDialog<VB : ViewDataBinding>(
    context: Context,
    themeResId: Int = R.style.ThemeBottomSheetDialog
) : BottomSheetDialog(context, themeResId) {

    lateinit var mBinding: VB

    init {
        createContentView()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        LanguageUtils.setLocale(context)
        super.onCreate(savedInstanceState)

        initViews()
        onClickViews()
    }

    private fun createContentView() {
        val layoutView = getLayoutDialog()
        if (!::mBinding.isInitialized) {
            mBinding =
                DataBindingUtil.inflate(LayoutInflater.from(context), layoutView, null, false)
        }
        setContentView(mBinding.root)
    }

    abstract fun getLayoutDialog(): Int

    open fun initViews() {}

    open fun onClickViews() {}
}