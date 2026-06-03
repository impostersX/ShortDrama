package com.shorttv.box.drama.shortquick.views.activities.language

import android.content.Intent
import androidx.activity.viewModels
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.data.models.LanguageModel
import com.shorttv.box.drama.shortquick.databinding.ActivityLanguageBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.utils.LanguageUtils
import com.shorttv.box.drama.shortquick.utils.SharePrefUtils
import com.shorttv.box.drama.shortquick.views.activities.onboard.OnboardActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseActivity
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.parcelable


class LanguageDupActivity : BaseActivity<ActivityLanguageBinding>() {
    private val mViewModel: LanguageViewModel by viewModels()
    private var languageAdapter: LanguageAdapter? = null
    private var listLanguage = arrayListOf<LanguageModel>()
    private var languageModel: LanguageModel? = null
    private var positionLanguageSelected = -1

    override fun getLayoutActivity(): Int {
        return R.layout.activity_language
    }

    override fun initViews() {
        super.initViews()
        intent?.let {
            if (it.hasExtra(AppConstants.POSITION_LANGUAGE_SELECTED)) {
                positionLanguageSelected =
                    it.getIntExtra(AppConstants.POSITION_LANGUAGE_SELECTED, -1)
                languageModel = it.parcelable<LanguageModel>(AppConstants.OBJ_LANGUAGE)
            }
        }

        initList()

        if (AppUtils.isSession2()) {
            logEvent("language_2_ss_view")
        } else {
            logEvent("language_2_view")
        }
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.btnNext.setOnClickListener {
            logEvent("language_2_click_save")
            onClickDone()
        }
    }

    private fun initList() {
        listLanguage.clear()
        listLanguage.addAll(mViewModel.listLanguageFull)

        mViewModel.getLanguageDevice()?.let { language ->
            if (language in listLanguage) {
                val data = language.copy()
                listLanguage.remove(language)
                listLanguage.add(0, data)
            }
        }

        languageAdapter = LanguageAdapter(isLanguageDup = true) { languageModel, position ->
            this.languageModel = languageModel
        }
        languageAdapter?.submitData(listLanguage)
        languageAdapter?.setSelectedItem(positionLanguageSelected)

        mBinding.rvLanguage.apply {
            setHasFixedSize(true)
            adapter = languageAdapter
        }
    }

    private fun onClickDone() {
        languageModel?.let { model ->
            SharePrefUtils.putString(AppConstants.KEY_LANGUAGE_CODE, model.isoLanguage)
            SharePrefUtils.putString(AppConstants.KEY_LANGUAGE_COUNTRY, model.countryLanguage)
        }
        LanguageUtils.setLocale(this)
        val intent = Intent(this@LanguageDupActivity, OnboardActivity::class.java)
        intent.putExtra(AppConstants.OBJ_LANGUAGE, languageModel)
        startActivity(intent)
        finish()
    }

    override fun onBackPressedCallback() {}
}
