package com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.fragments

import android.content.Intent
import android.util.Log
import androidx.annotation.OptIn
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.util.UnstableApi
import com.google.common.reflect.TypeToken
import com.google.gson.Gson
import com.module.core_api_storage.model_ui.DramaGenresUIModel
import com.module.core_api_storage.model_ui.DramaUIModel
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.FragmentHistotyBinding
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.adapter.HistoryMovieAdapter
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.viewmodel.HistoryViewModel
import com.shorttv.box.drama.shortquick.views.activities.play_movie.PlayMovieActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HistoryFragment : BaseFragment<FragmentHistotyBinding>() {
    private val viewModel: HistoryViewModel by activityViewModels()
    private var historyAdapter: HistoryMovieAdapter? = null
    override fun getLayoutFragment(): Int = R.layout.fragment_histoty

    @OptIn(UnstableApi::class)
    override fun initViews() {
        super.initViews()
        activity?.let { act ->
            historyAdapter = HistoryMovieAdapter(act) {
                val movies = DramaWithGenresUIModel(
                    dramaUIModel = DramaUIModel(
                        dramaId = it.dramaId,
                        dramaName = it.name,
                        dramaDescription = it.description,
                        dramaThumb = it.thumb,
                        dramaTrailer = it.dramaTrailer,
                        totalEpisode = it.totalEpisode
                    ),
                    dramaGenresUIModel = Gson().fromJson<List<DramaGenresUIModel>>(
                        it.genresJson,
                        object : TypeToken<List<DramaGenresUIModel>>() {}.type
                    ) ?: emptyList(),
                )
                val intent = Intent(act, PlayMovieActivity::class.java)
                intent.putExtra(AppConstants.OBJ_MOVIE, movies)
                intent.putExtra(AppConstants.CURRENT_EPISODE_MOVIE_ID, it.episodeId)
                startActivity(intent)
            }
            mBinding.rvMyHistory.adapter = historyAdapter
        }
    }

    override fun onClickViews() {
        super.onClickViews()
    }

    override fun observerData() {
        super.observerData()
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.watchHistory.collect { list ->
                Log.e("MOVIE", "observerData: history: ${list.size}")
                if (list.isNotEmpty()) {
                    mBinding.rvMyHistory.visibleView()
                    mBinding.llEmpty.goneView()
                    historyAdapter?.submitData(list)
                } else {
                    mBinding.rvMyHistory.goneView()
                    mBinding.llEmpty.visibleView()
                }
            }
        }
    }
}
