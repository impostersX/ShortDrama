package com.shorttv.box.drama.shortquick.views.activities.main.fragments.home

import android.content.Intent
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.FragmentHomeBinding
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.adapter.HomeViewPager
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.adapter.TabHomeAdapter
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.fragments.HomeCategoryFragment
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.fragments.HomeNewFragment
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.fragments.HomeRankingFragment
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.fragments.HomeTrendingFragment
import com.shorttv.box.drama.shortquick.views.activities.search.SearchActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha
import com.shorttv.box.drama.shortquick.views.customs.ViewCommon
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>() {
    private var tabHomeAdapter: TabHomeAdapter? = null;
    private var homeViewPager: HomeViewPager? = null
    override fun getLayoutFragment(): Int = R.layout.fragment_home
    override fun initViews() {
        super.initViews()
        setUpTabHome()
        setUpViewPager()
    }
    private fun setUpViewPager() {
        activity?.let { act ->
            homeViewPager = HomeViewPager(act)
            homeViewPager?.submitFragments(
                listOf(
                    HomeTrendingFragment(),
                    HomeNewFragment(),
                    HomeRankingFragment(),
                    HomeCategoryFragment()
                )
            )
            mBinding.vpHome.adapter = homeViewPager
            mBinding.vpHome.registerOnPageChangeCallback(object :
                ViewPager2.OnPageChangeCallback() {

                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    tabHomeAdapter?.setSelectedItem(position)
                    ViewCommon.scrollToCenter(act, position, mBinding.rvCateHome)
                }

                override fun onPageScrolled(
                    position: Int,
                    positionOffset: Float,
                    positionOffsetPixels: Int
                ) {}
                override fun onPageScrollStateChanged(state: Int) {
                    when (state) {
                        ViewPager2.SCROLL_STATE_IDLE -> {}
                        ViewPager2.SCROLL_STATE_DRAGGING -> {}
                        ViewPager2.SCROLL_STATE_SETTLING -> {}
                    }
                }
            })
        }
    }
    override fun onClickViews() {
        super.onClickViews()
        activity?.let { act ->
            mBinding.llSearch.onClickAlpha {
                val intent = Intent(act, SearchActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun setUpTabHome() {
        activity?.let { act ->
            val listCate = listOf(
                getString(R.string.trending),
                getString(R.string.news),
                getString(R.string.ranking),
                getString(R.string.category)
            )
            tabHomeAdapter = TabHomeAdapter(act, onClickItem = { pos ->
                ViewCommon.scrollToCenter(act, pos, mBinding.rvCateHome)
                mBinding.vpHome.setCurrentItem(pos, false)
            })
            mBinding.rvCateHome.apply {
                layoutManager = androidx.recyclerview.widget.GridLayoutManager(act, 4)
                adapter = tabHomeAdapter
            }
            tabHomeAdapter?.submitData(listCate)
        }
    }
}