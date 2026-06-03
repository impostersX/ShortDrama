package com.shorttv.box.drama.shortquick.views.fragments.onboard

import android.content.Intent
import com.bumptech.glide.Glide
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.FragmentOnboardBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.views.activities.main.MainActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.setTextById

class Onboard3Fragment : BaseFragment<FragmentOnboardBinding>() {
    companion object {
        fun newInstance(): Onboard3Fragment {
            val fragment = Onboard3Fragment()
            return fragment
        }
    }

    override fun getLayoutFragment(): Int {
        return R.layout.fragment_onboard
    }

    override fun initViews() {
        super.initViews()
        Glide.with(this).load(R.drawable.img_onboard_3).into(mBinding.ivThumb)
        mBinding.tvTitle.setTextById(R.string.title_on_boarding_3)
        mBinding.tvContent.setTextById(R.string.content_on_boarding_3)
        mBinding.lavHand.goneView()

        mBinding.ivIndicator1.setImageResource(R.drawable.circle_indicator)
        mBinding.ivIndicator2.setImageResource(R.drawable.circle_indicator)
        mBinding.ivIndicator3.setImageResource(R.drawable.circle_indicator_selected)
        mBinding.tvNext.setTextById(R.string.text_get_started)

        activity?.let { act ->
            if (AppUtils.isSession2()) {
                logEvent("onboarding_3_ss_view")
            } else {
                logEvent("onboarding_3_view")
            }
        }
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.tvNext.setOnClickListener {
            logEvent("onboarding_3_start_click")
            onNextActivity()
        }
    }

    private fun onNextActivity() {
        activity?.let { act ->
            val intent = Intent(act, MainActivity::class.java)
            startActivity(intent)
            act.finish()
        }
    }
}
