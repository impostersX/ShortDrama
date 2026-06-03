package com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.fragments

import android.content.Intent
import androidx.annotation.OptIn
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.util.UnstableApi
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.FragmentHomeRankingBinding
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.adapter.HomeRankingAdapter
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.viewmodel.HomeRankingViewModel
import com.shorttv.box.drama.shortquick.views.activities.play_movie.PlayMovieActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class HomeRankingFragment : BaseFragment<FragmentHomeRankingBinding>() {

    private var homeRankingAdapter: HomeRankingAdapter? = null
    private val viewModel: HomeRankingViewModel by activityViewModels()

    override fun getLayoutFragment(): Int = R.layout.fragment_home_ranking

    @OptIn(UnstableApi::class)
    override fun initViews() {
        super.initViews()
        activity?.let { act ->
            homeRankingAdapter = HomeRankingAdapter(act, false) { movie ->
                activity?.let { act ->
                    val intent = Intent(act, PlayMovieActivity::class.java)
                    intent.putExtra(AppConstants.OBJ_MOVIE, movie)
                    startActivity(intent)
                }
            }
            mBinding.rcvRanking.adapter = homeRankingAdapter
        }
        viewModel.loadRanking()
    }

    override fun onClickViews() {
        super.onClickViews()
    }

    override fun observerData() {
        super.observerData()
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ranking.collect { list ->
                if (list.isNotEmpty()) {
                    mBinding.llEmpty.goneView()
                    mBinding.rcvRanking.visibleView()
                    homeRankingAdapter?.submitData(list)
                } else {
                    mBinding.llEmpty.visibleView()
                    mBinding.rcvRanking.goneView()
                }
            }
        }
    }
}
