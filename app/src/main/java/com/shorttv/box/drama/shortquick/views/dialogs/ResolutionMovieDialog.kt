package com.shorttv.box.drama.shortquick.views.dialogs

import android.app.Activity
import androidx.recyclerview.widget.LinearLayoutManager
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.data.models.ResolutionMovieModel
import com.shorttv.box.drama.shortquick.databinding.DialogResolutionMovieBinding
import com.shorttv.box.drama.shortquick.utils.DataUtils
import com.shorttv.box.drama.shortquick.views.activities.play_movie.adapter.ResolutionMovieAdapter
import com.shorttv.box.drama.shortquick.views.bases.BaseBottomSheetDialog
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha

class ResolutionMovieDialog(
    val activity: Activity,
    private var currentResolutionIndex: Int,
    val onClickItem: (ResolutionMovieModel) -> Unit
) : BaseBottomSheetDialog<DialogResolutionMovieBinding>(activity) {
    private var resolutionMovieAdapter: ResolutionMovieAdapter? = null
    override fun getLayoutDialog(): Int = R.layout.dialog_resolution_movie

    override fun initViews() {
        super.initViews()
        resolutionMovieAdapter = ResolutionMovieAdapter { item ->
            onClickItem(item)
            dismiss()
        }
        mBinding.rvResolutionMovie.apply {
            adapter = resolutionMovieAdapter
            layoutManager = LinearLayoutManager(activity, LinearLayoutManager.VERTICAL, false)
        }
        resolutionMovieAdapter?.submitListData(DataUtils.listResolution, currentResolutionIndex)

    }

    override fun onClickViews() {
        super.onClickViews()
        mBinding.ivClose.onClickAlpha {
            dismiss()
        }
    }

}
