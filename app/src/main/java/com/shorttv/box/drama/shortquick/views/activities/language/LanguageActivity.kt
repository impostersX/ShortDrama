package com.shorttv.box.drama.shortquick.views.activities.language

import android.content.Intent
import androidx.activity.viewModels
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.data.models.LanguageModel
import com.shorttv.box.drama.shortquick.databinding.ActivityLanguageBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.views.bases.BaseActivity
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView

class LanguageActivity : BaseActivity<ActivityLanguageBinding>() {
    private val mViewModel: LanguageViewModel by viewModels()
    private var languageAdapter: LanguageAdapter? = null
    private var listLanguage = arrayListOf<LanguageModel>()

    override fun getLayoutActivity(): Int {
        return R.layout.activity_language
    }

    override fun initViews() {
        super.initViews()
        initList()
        mBinding.btnNext.goneView()
        if (AppUtils.isSession2()) {
            logEvent("language_1_ss_view")
        } else {
            logEvent("language_1_view")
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

        languageAdapter = LanguageAdapter() { languageModel, position ->
            logEvent("language_1_click_language")
            val intent = Intent(this@LanguageActivity, LanguageDupActivity::class.java)
            intent.putExtra(AppConstants.OBJ_LANGUAGE, languageModel)
            intent.putExtra(AppConstants.POSITION_LANGUAGE_SELECTED, position)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }
        languageAdapter?.submitData(listLanguage)

        mBinding.rvLanguage.apply {
            setHasFixedSize(true)
            adapter = languageAdapter
        }
    }

    override fun onBackPressedCallback() {
    }

}
