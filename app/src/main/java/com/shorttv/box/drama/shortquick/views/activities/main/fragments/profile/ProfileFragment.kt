package com.shorttv.box.drama.shortquick.views.activities.main.fragments.profile

import android.content.Intent
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.FragmentProfileBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.utils.ShareUtils
import com.shorttv.box.drama.shortquick.views.activities.language.LanguageSettingActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha
import com.shorttv.box.drama.shortquick.views.dialogs.FeedbackDialog
import com.shorttv.box.drama.shortquick.views.dialogs.RateAppDialog

class ProfileFragment : BaseFragment<FragmentProfileBinding>() {
    override fun getLayoutFragment(): Int = R.layout.fragment_profile
    override fun initViews() {
        super.initViews()
    }

    override fun onClickViews() {
        super.onClickViews()
        activity?.let { act ->
            mBinding.llButtonLanguage.onClickAlpha {
                val intent = Intent(act, LanguageSettingActivity::class.java)
                startActivity(intent)
            }
            mBinding.llButtonFeedback.onClickAlpha {
                FeedbackDialog(act).show()
            }
            mBinding.llButtonPrivacy.onClickAlpha {
                AppUtils.openBrowser(act, AppConstants.PRIVACY_POLICY_URL)
            }
            mBinding.llButtonRateUs.onClickAlpha {
                RateAppDialog(act).show()
            }
            mBinding.llButtonShareApp.onClickAlpha {
                ShareUtils.shareApp(act)
            }
        }
    }
}