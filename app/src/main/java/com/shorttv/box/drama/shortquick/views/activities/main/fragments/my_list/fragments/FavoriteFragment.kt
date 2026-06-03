package com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.fragments

import android.content.Intent
import android.util.Log
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.google.common.reflect.TypeToken
import com.google.gson.Gson
import com.module.core_api_storage.model_ui.DramaGenresUIModel
import com.module.core_api_storage.model_ui.DramaUIModel
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.FragmentFavoriteBinding
import com.shorttv.box.drama.shortquick.utils.SharePrefUtils
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.adapter.FavouriteAdapter
import com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.viewmodel.FavoriteViewModel
import com.shorttv.box.drama.shortquick.views.activities.play_movie.PlayMovieActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseFragment
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView
import com.shorttv.box.drama.shortquick.views.dialogs.RemoveFavouriteDialog
import kotlinx.coroutines.launch

class FavoriteFragment : BaseFragment<FragmentFavoriteBinding>() {
    private var favouriteAdapter: FavouriteAdapter? = null
    private val viewModel: FavoriteViewModel by activityViewModels()

    override fun getLayoutFragment(): Int = R.layout.fragment_favorite
    override fun initViews() {
        super.initViews()
        activity?.let { act ->
            favouriteAdapter = FavouriteAdapter(
                act,
                onClickItem = { movie ->
                    activity?.let { act ->
                        val intent = Intent(act, PlayMovieActivity::class.java)
                        intent.putExtra(AppConstants.OBJ_MOVIE, movie)
                        startActivity(intent)
                    }
                },
                onClickRemoveItem = {
                    RemoveFavouriteDialog(act) {
                        viewModel.removeFromFavourite(it.dramaUIModel.dramaId)
                        SharePrefUtils.putBoolean(it.dramaUIModel.dramaId, false)
                    }.show()
                }
            )
        }
        mBinding.rvMyFavourite.adapter = favouriteAdapter
    }

    override fun onClickViews() {
        super.onClickViews()
    }

    override fun observerData() {
        super.observerData()
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.favouriteMovies.collect { list ->
                Log.e("MOVIE", "observerData: favourite: ${list.size}")
                if (list.isNotEmpty()) {
                    mBinding.rvMyFavourite.visibleView()
                    mBinding.llEmpty.goneView()
                    val movies = list.map {
                        DramaWithGenresUIModel(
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
                    }
                    favouriteAdapter?.submitData(movies)
                } else {
                    mBinding.rvMyFavourite.goneView()
                    mBinding.llEmpty.visibleView()
                }
            }
        }
    }
}
