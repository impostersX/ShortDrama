package com.shorttv.box.drama.shortquick.views.fragments.onboard


import com.bumptech.glide.Glide
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.FragmentOnboardBinding
import com.shorttv.box.drama.shortquick.utils.AppUtils
import com.shorttv.box.drama.shortquick.views.activities.onboard.OnboardActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.onClick
import com.shorttv.box.drama.shortquick.views.bases.ext.setTextById


class Onboard1Fragment : BaseFragment<FragmentOnboardBinding>() {
    companion object {
        fun newInstance(): Onboard1Fragment {
            val fragment = Onboard1Fragment()
            return fragment
        }
    }

    override fun getLayoutFragment(): Int {
        return R.layout.fragment_onboard
    }

    override fun initViews() {
        super.initViews()

        Glide.with(this).load(R.drawable.img_onboard_1).into(mBinding.ivThumb)
        mBinding.tvTitle.setTextById(R.string.title_on_boarding_1)
        mBinding.tvContent.setTextById(R.string.content_on_boarding_1)

        mBinding.lavHand.goneView()

        mBinding.ivIndicator1.setImageResource(R.drawable.circle_indicator_selected)
        mBinding.ivIndicator2.setImageResource(R.drawable.circle_indicator)
        mBinding.ivIndicator3.setImageResource(R.drawable.circle_indicator)
        mBinding.tvNext.setTextById(R.string.text_next)

        activity?.let { act ->
            if (AppUtils.isSession2()) {
                logEvent("onboarding_1_ss_view")
            } else {
                logEvent("onboarding_1_view")
            }
        }
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.tvNext.onClick {
            activity?.let { act ->
                if (act is OnboardActivity) {
                    act.onNextPage()
                }
            }
        }
    }

}
