package com.shorttv.box.drama.shortquick.views.dialogs

import android.app.Activity
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.data.models.PlayMovieSpeedModel
import com.shorttv.box.drama.shortquick.databinding.DialogPlaySpeedMovieBinding
import com.shorttv.box.drama.shortquick.utils.DataUtils
import com.shorttv.box.drama.shortquick.views.activities.play_movie.adapter.PlayMovieSpeedAdapter
import com.shorttv.box.drama.shortquick.views.bases.BaseBottomSheetDialog
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha

class PlaySpeedMovieDialog(
    val activity: Activity,
    val currentSpeed: Int,
    val onClickItem: (PlayMovieSpeedModel) -> Unit
) : BaseBottomSheetDialog<DialogPlaySpeedMovieBinding>(activity) {
    private var playMovieSpeedAdapter: PlayMovieSpeedAdapter? = null

    override fun initViews() {
        super.initViews()
        playMovieSpeedAdapter = PlayMovieSpeedAdapter(activity) { item ->
            onClickItem(item)
            dismiss()
        }
        mBinding.rvPlaySpeed.adapter = playMovieSpeedAdapter
        playMovieSpeedAdapter?.submitData(DataUtils.listPlaySpeedMovie, currentSpeed)
    }

    override fun getLayoutDialog(): Int = R.layout.dialog_play_speed_movie

    override fun onClickViews() {
        super.onClickViews()
        mBinding.ivClose.onClickAlpha {
            dismiss()
        }
    }
}