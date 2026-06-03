package com.shorttv.box.drama.shortquick.views.activities.see_more.popular

import android.content.Intent
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.app.AppConstants
import com.shorttv.box.drama.shortquick.databinding.ActivitySeeMorePopularBinding
import com.shorttv.box.drama.shortquick.views.activities.play_movie.PlayMovieActivity
import com.shorttv.box.drama.shortquick.views.activities.search.SearchActivity
import com.shorttv.box.drama.shortquick.views.bases.BaseActivity
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SeeMorePopularActivity : BaseActivity<ActivitySeeMorePopularBinding>() {
    private var seeMorePopularAdapter: SeeMorePopularAdapter? = null
    private var listPopular: MutableList<DramaWithGenresUIModel> = mutableListOf()
    override fun getLayoutActivity(): Int = R.layout.activity_see_more_popular
    override fun initViews() {
        super.initViews()
        if (intent.hasExtra("POPULAR_LIST")) {
            val list = intent.getParcelableArrayListExtra<DramaWithGenresUIModel>("POPULAR_LIST")
            list?.let {
                listPopular.clear()
                listPopular.addAll(it)
            }
        }
        initAdapter()
    }

    @OptIn(UnstableApi::class)
    private fun initAdapter() {
        seeMorePopularAdapter = SeeMorePopularAdapter(this) { movie ->
            val intent = Intent(this, PlayMovieActivity::class.java)
            intent.putExtra(AppConstants.OBJ_MOVIE, movie)
            startActivity(intent)
        }
        mBinding.rvItemCate.adapter = seeMorePopularAdapter
        if (listPopular.isNotEmpty()) {
            seeMorePopularAdapter?.submitData(listPopular)
        }
    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.ivBack.onClickAlpha {
            finish()
        }
        mBinding.btnSearch.onClickAlpha {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
    }
}
