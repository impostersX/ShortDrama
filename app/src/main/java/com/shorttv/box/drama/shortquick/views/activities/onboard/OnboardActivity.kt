package com.shorttv.box.drama.shortquick.views.activities.onboard

import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.ActivityOnboardBinding
import com.shorttv.box.drama.shortquick.utils.applyInsetsBottomPadding
import com.shorttv.box.drama.shortquick.views.bases.BaseActivity
import com.shorttv.box.drama.shortquick.views.fragments.onboard.Onboard1Fragment
import com.shorttv.box.drama.shortquick.views.fragments.onboard.Onboard2Fragment
import com.shorttv.box.drama.shortquick.views.fragments.onboard.Onboard3Fragment

class OnboardActivity : BaseActivity<ActivityOnboardBinding>() {
    private var onboardAdapter: OnboardAdapter? = null

    override fun getLayoutActivity(): Int {
        return R.layout.activity_onboard
    }

    override fun initViews() {
        super.initViews()
        mBinding.root.applyInsetsBottomPadding()
        initList()
    }

    private fun initList() {
        val listFragment: ArrayList<Fragment> = arrayListOf(
            Onboard1Fragment.newInstance(),
            Onboard2Fragment.newInstance(),
            Onboard3Fragment.newInstance()
        )

        onboardAdapter = OnboardAdapter(this)
        onboardAdapter?.submitData(listFragment)
        mBinding.vpOnBoarding.apply {
            offscreenPageLimit = 1
            currentItem = 0
            adapter = onboardAdapter
            orientation = ViewPager2.ORIENTATION_HORIZONTAL
        }
    }

    fun onNextPage() {
        onboardAdapter?.let {
            if (mBinding.vpOnBoarding.currentItem + 1 < it.itemCount) {
                mBinding.vpOnBoarding.currentItem += 1
            }
        }
    }

    override fun onBackPressedCallback() {}
}
